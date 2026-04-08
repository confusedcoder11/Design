package org.bhupendra.year26.busbookingsystem;

import lombok.Getter;
import lombok.Setter;

import java.util.*;

@Getter
class Booking {
    String bookingId;
    String userId;
    List<Seat> seats;
    @Setter
    BookingStatus status;

    public Booking(String bookingId, String userId, List<Seat> seats) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.seats = seats;
        this.status = BookingStatus.INITIATED;
    }
}

