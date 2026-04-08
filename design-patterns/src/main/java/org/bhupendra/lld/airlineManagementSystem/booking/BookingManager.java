package org.bhupendra.lld.airlineManagementSystem.booking;

import org.bhupendra.lld.airlineManagementSystem.flight.Flight;
import org.bhupendra.lld.airlineManagementSystem.Passenger;
import org.bhupendra.lld.airlineManagementSystem.seat.Seat;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class BookingManager {
//
    private static BookingManager instance;
    private Map<String,Booking> bookings;
    private final Object lock = new Object();

    private BookingManager() {
        bookings = new HashMap<>();
    }

    public synchronized static BookingManager getInstance() {
        if (instance == null) {
            instance = new BookingManager();
        }
        return instance;
    }

    public Booking createBooking(Flight flight, Seat seat, Passenger passenger, double amount) {
        String bookingId = UUID.randomUUID().toString();
        Booking booking = new Booking(bookingId, seat, flight, amount, passenger);
        synchronized (lock) {
            bookings.put(bookingId, booking);
            passenger.addToHistory(booking);
        }
        return booking;
    }

    public void cancelBooking(String bookingId){
        synchronized (lock) {
            Booking booking = bookings.get(bookingId);
            if(booking!=null){
                booking.updateBooking(BookingStatus.CANCELLED);
            }
        }
    }

}
