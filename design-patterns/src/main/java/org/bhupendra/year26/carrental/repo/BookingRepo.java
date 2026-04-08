package org.bhupendra.year26.carrental.repo;

import org.bhupendra.year26.carrental.model.Booking;

import java.util.*;

public class BookingRepo {
    private final Map<String, Booking> bookings = new HashMap<>();

    public void addBooking(Booking booking) {
        bookings.put(booking.getBookingId(), booking);
    }

    public Optional<Booking> getBookingById(String bookingId) {
        return Optional.ofNullable(bookings.get(bookingId));
    }

    public void removeBooking(String bookingId) {
        Booking booking = bookings.remove(bookingId);
        if (booking != null) {
            booking.getVehicle().getIsBooked().set(false);
        }
    }

    public List<Booking> getAllBookings() {
        return new ArrayList<>(bookings.values());
    }
}
