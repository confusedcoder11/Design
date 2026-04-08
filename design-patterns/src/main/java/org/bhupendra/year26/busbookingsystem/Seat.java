package org.bhupendra.year26.busbookingsystem;

import lombok.Getter;

@Getter
public class Seat {

    private final String seatId;
    private SeatStatus status;

    public Seat(String seatId) {
        this.seatId = seatId;
        this.status = SeatStatus.AVAILABLE;
    }

    public synchronized boolean tryReserve() {
        if (this.status == SeatStatus.AVAILABLE) {
            this.status = SeatStatus.RESERVED;
            return true;
        }
        return false;
    }

    public synchronized void book() {
        this.status = SeatStatus.BOOKED;
    }

    public synchronized void release() {
        this.status = SeatStatus.AVAILABLE;
    }
}
