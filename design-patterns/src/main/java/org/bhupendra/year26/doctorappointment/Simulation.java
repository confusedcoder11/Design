package org.bhupendra.year26.doctorappointment;

import org.bhupendra.year26.doctorappointment.dto.DoctorSlot;
import org.bhupendra.year26.doctorappointment.enums.Specialization;
import org.bhupendra.year26.doctorappointment.model.Booking;
import org.bhupendra.year26.doctorappointment.model.Doctor;
import org.bhupendra.year26.doctorappointment.model.Patient;
import org.bhupendra.year26.doctorappointment.repository.*;
import org.bhupendra.year26.doctorappointment.service.*;
import org.bhupendra.year26.doctorappointment.strategy.*;

import java.util.List;

public class Simulation {
    public static void main(String[] args) throws Exception {
        DoctorRepo doctorRepository = new DoctorRepo();
        PatientRepo patientRepository = new PatientRepo();
        BookingRepo bookingRepository = new BookingRepo();

        DoctorService doctorService = new DoctorService(doctorRepository);
        PatientService patientService = new PatientService(patientRepository);
        BookingService bookingService = new BookingService(bookingRepository, doctorRepository, patientRepository);
        RankingStrategy rankStrategy = new TimeBasedRanking();

        // Register doctors
        Doctor curious = doctorService.register("Curious", Specialization.CARDIOLOGIST, 4.5);
        Doctor dreadful = doctorService.register("Dreadful", Specialization.CARDIOLOGIST, 3.8);
        Doctor daring = doctorService.register("Daring", Specialization.DERMATOLOGIST, 4.2);

        // Declare availability
        doctorService.declareAvailability(curious.getId(), List.of("9:30", "12:30", "16:00"));
        doctorService.declareAvailability(dreadful.getId(), List.of("12:30", "13:00"));


        // Register patients
        Patient p1 = patientService.register("Shubh");
        Patient p2 = patientService.register("Kunal");

        // Search slots
        System.out.println("Available Cardiologist slots:");
        List<DoctorSlot> slots = bookingService.search(Specialization.CARDIOLOGIST, rankStrategy);
        for (DoctorSlot slot : slots) {
            System.out.println(slot.getDoctor().getName() + " - " + slot.getSlot());
        }

        // Book slots
        Booking b1 = bookingService.book(p1.getId(), curious.getId(), "12:30");

        // Bookings of Doctor Curious
        System.out.println("\nDoctor Curious bookings:");
        for (Booking b : bookingService.viewBookingsByDoctor(curious.getId())) {
            System.out.println("Booking: Patient ID " + patientService.findById(b.getPatientId()).getName() + ", Slot " + b.getSlot());
        }

        // Try booking same slot for another patient
        try {
            Booking b2 = bookingService.book(p2.getId(), curious.getId(), "12:30");
        } catch (Exception e) {
            System.out.println("\nPatient 2 waitlisted: " + e.getMessage());
        }

        // Cancel booking and observe waitlist trigger
        bookingService.cancelBooking(b1.getBookingId());

        // Final bookings
        System.out.println("\nDoctor Curious bookings:");
        for (Booking b : bookingService.viewBookingsByDoctor(curious.getId())) {
            System.out.println("Booking: Patient ID " + patientService.findById(b.getPatientId()).getName() + ", Slot " + b.getSlot());
        }
    }
}
