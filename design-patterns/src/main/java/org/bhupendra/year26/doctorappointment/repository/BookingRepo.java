package org.bhupendra.year26.doctorappointment.repository;

import org.bhupendra.year26.doctorappointment.model.Booking;

import java.util.*;

public class BookingRepo {
    private Map<String, Booking> bookings=new HashMap<>();
    private final Map<String, Queue<String>> bookingQueue=new HashMap<>();
    // doctorId + - + slot -> slot is startTIme = 123-09:30

    public void save(Booking booking){
        bookings.put(booking.getBookingId(),booking);
    }

    public void delete(String bookingId){
        bookings.remove(bookingId);
    }

    public void addToWaitingQueue(String doctorSlotKey, String patientId){
        bookingQueue.putIfAbsent(doctorSlotKey,new LinkedList<>());
        bookingQueue.get(doctorSlotKey).offer(patientId);
    }

    public String popFromWaitQueue(String doctorSlotKey){
        if(!bookingQueue.containsKey(doctorSlotKey)){
            System.out.println("No booking found for doctor slot key"+doctorSlotKey);
            return null;
        }
        return bookingQueue.get(doctorSlotKey).poll();
    }

    public Optional<Booking> findById(String bookingId){
        if(bookings.containsKey(bookingId)){
            return Optional.of(bookings.get(bookingId));
        }
        return Optional.empty();
    }


    public List<Booking> findBookingsByDoctor(String doctorId){
        return bookings.values().stream()
                .filter(booking -> booking.getDoctorId().equals(doctorId))
                .toList();
    }

    public List<Booking> findBookingsByPatient(String patientId){
        return bookings.values().stream()
                .filter(booking -> booking.getPatientId().equals(patientId))
                .toList();
    }


}
