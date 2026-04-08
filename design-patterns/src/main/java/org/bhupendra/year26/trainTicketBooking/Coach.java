package org.bhupendra.year26.trainTicketBooking;

import lombok.Getter;

import java.util.*;
import java.util.concurrent.locks.ReentrantLock;

public class Coach {
    @Getter
    private final String coachId;
    private final List<Seat> seats;
    @Getter
    private final ReentrantLock lock = new ReentrantLock();

    public Coach(String coachId, int seatCount) {
        this.coachId = coachId;
        this.seats = new ArrayList<>();
        for (int i = 1; i <= seatCount; i++) {
            seats.add(new Seat(i));
        }
    }

    public List<Seat> getAvailableSeats(int count) {
        List<Seat> result = new ArrayList<>();
        for (Seat seat : seats) {
            if (seat.getStatus() == SeatStatus.AVAILABLE) {
                result.add(seat);
                if (result.size() == count) break;
            }
        }
        return result.size() == count ? result : Collections.emptyList();
    }
}
