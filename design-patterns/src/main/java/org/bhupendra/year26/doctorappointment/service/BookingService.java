package org.bhupendra.year26.doctorappointment.service;

import org.bhupendra.year26.doctorappointment.BookingNotFound;
import org.bhupendra.year26.doctorappointment.DoctorNotFound;
import org.bhupendra.year26.doctorappointment.PatientNotFound;
import org.bhupendra.year26.doctorappointment.dto.DoctorSlot;
import org.bhupendra.year26.doctorappointment.enums.Specialization;
import org.bhupendra.year26.doctorappointment.model.Booking;
import org.bhupendra.year26.doctorappointment.model.Doctor;
import org.bhupendra.year26.doctorappointment.model.Patient;
import org.bhupendra.year26.doctorappointment.repository.BookingRepo;
import org.bhupendra.year26.doctorappointment.repository.DoctorRepo;
import org.bhupendra.year26.doctorappointment.repository.PatientRepo;
import org.bhupendra.year26.doctorappointment.strategy.RankingStrategy;

import java.util.*;

public class BookingService {
    private final BookingRepo bookingRepo;
    private final DoctorRepo doctorRepo;
    private final PatientRepo patientRepo;


    public BookingService(BookingRepo bookingRepo, DoctorRepo doctorRepo, PatientRepo patientRepo) {
        this.bookingRepo = bookingRepo;
        this.doctorRepo = doctorRepo;
        this.patientRepo = patientRepo;
    }

    // Provide all available slots for particular specialization
    public List<DoctorSlot> search(Specialization specialization, RankingStrategy strategy) {
        List<Doctor> filteredDoctors = doctorRepo.getDoctorsBySpecialization(specialization);
        List<DoctorSlot> slots = new ArrayList<>();
        for(Doctor doctor : filteredDoctors) {
            for(Map.Entry<String,Boolean> entry : doctor.getAvailability().entrySet()) {
                if(entry.getValue()) {
                    slots.add(new DoctorSlot(doctor,entry.getKey()));
                }

            }
        }
        return strategy.sortDoctors(slots);
    }

    // book a slot of particular doctor -> if available book otherwise in waiting

    public Booking book(String patientId, String doctorId, String slot) throws Exception {
        Optional<Doctor> doctorOptional = doctorRepo.findById(doctorId);

        if(!doctorOptional.isPresent()) {
            throw new DoctorNotFound("Doctor not found with id "+doctorId);
        }
        Optional<Patient> patientOptional = patientRepo.findById(patientId);
        if(!patientOptional.isPresent()) {
            throw new PatientNotFound("Patient not found with id "+patientId);
        }
        Doctor doctor = doctorOptional.get();
        Patient patient = patientOptional.get();

        Map<String,Boolean> availability = doctor.getAvailability();

        // Trying to book invalid slot
        if(!availability.containsKey(slot)) {
            throw new RuntimeException("Invalid slot: Doctor has not declared availability for this slot.");
        }

        // duplicate booking not allowed
        for(Booking b : bookingRepo.findBookingsByPatient(patientId)) {
            if(b.getSlot().equals(slot)) {
                throw new RuntimeException("Patient already has an appointment at this time");
            }
        }

        // Book if slot is available
        if(availability.get(slot)) {
            availability.put(slot, false);
            Booking booking =  new Booking(doctorId, patientId, slot);
            bookingRepo.save(booking);
            System.out.println("Booking confirmed for patient "+patient.getName()+" with doctor "+doctor.getName());
            return booking;
        }else{
            String doctorSlotId = doctorId+"-"+slot;
            bookingRepo.addToWaitingQueue(doctorSlotId,patientId);
            throw new RuntimeException("Slot already booking, adding to waiting list");
        }



    }

    // cancel booking

    public void cancelBooking(String bookingId) throws Exception {
        Optional<Booking> bookingOptional = bookingRepo.findById(bookingId);
        if(!bookingOptional.isPresent()) {
            throw new BookingNotFound("Booking not found with id "+bookingId);
        }
        Booking booking = bookingOptional.get();
        Doctor doctor = doctorRepo.findById(booking.getDoctorId()).orElse(null);

        if(doctor == null) {
            throw new DoctorNotFound("Doctor not found with id "+booking.getDoctorId());
        }
        doctor.getAvailability().put(booking.getSlot(), true); // Mark slot as available


        bookingRepo.delete(booking.getBookingId());
        System.out.println("\n" + patientRepo.findById(booking.getPatientId()).get().getName() + " cancelled the booking for slot : " + booking.getSlot());

        String doctorSlotKey = booking.getDoctorId()+"-"+booking.getSlot();

        String patientId = bookingRepo.popFromWaitQueue(doctorSlotKey);

        book(patientId,booking.getDoctorId(),booking.getSlot());

    }

    public List<Booking> viewBookingsByDoctor(String doctorId) {
        return bookingRepo.findBookingsByDoctor(doctorId);
    }

    public List<Booking> viewBookingByPatient(String patientId) {
        return bookingRepo.findBookingsByPatient(patientId);
    }

}
