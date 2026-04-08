package org.bhupendra.year26.trainTicketBooking.waitingListFeature;

import lombok.Getter;

import java.util.*;
import java.util.concurrent.locks.ReentrantLock;

@Getter
public class Coach {
    private final String coachId;
    private final List<Seat> seats = new ArrayList<>();
    private final ReentrantLock lock = new ReentrantLock();

    public Coach(String coachId, int seatCount) {
        this.coachId = coachId;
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

    public int availableCount() {
        return (int) seats.stream()
                .filter(s -> s.getStatus() == SeatStatus.AVAILABLE)
                .count();
    }
}

