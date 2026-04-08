package org.bhupendra.year26.trainTicketBooking.waitingListFeature;

import lombok.Getter;

@Getter
public class Seat {
    private final int seatNumber;
    private SeatStatus status = SeatStatus.AVAILABLE;

    public Seat(int seatNumber) {
        this.seatNumber = seatNumber;
    }

    public void book() {
        this.status = SeatStatus.BOOKED;
    }
    public void release() {
        this.status = SeatStatus.AVAILABLE;
    }

}

