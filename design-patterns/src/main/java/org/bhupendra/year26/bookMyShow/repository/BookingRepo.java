package org.bhupendra.year26.bookMyShow.repository;

import org.bhupendra.year26.bookMyShow.models.Booking;

import java.util.HashMap;

public class BookingRepo {
    private final HashMap<String, Booking> bookings=new HashMap<>();

    public void save(Booking booking){
        bookings.put(booking.getId(),booking);
    }
    public Booking findById(String id){
        return bookings.get(id);
    }
}
