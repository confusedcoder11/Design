package org.bhupendra.year26.trainTicketBooking;

import lombok.Getter;
import lombok.Setter;

@Getter
public class Seat {
    private final int seatNumber;
    @Setter
    private SeatStatus status;

    public Seat(int seatNumber) {
        this.seatNumber = seatNumber;
        this.status = SeatStatus.AVAILABLE;
    }

}

