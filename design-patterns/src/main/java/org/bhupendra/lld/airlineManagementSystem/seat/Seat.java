package org.bhupendra.lld.airlineManagementSystem.seat;


import lombok.Getter;

@Getter
public class Seat {
    private String seatNumber;
    private SeatClass seatClass;
    private SeatStatus seatStatus;

    public Seat(String seatNumber, SeatClass seatClass) {
        this.seatNumber = seatNumber;
        this.seatClass = seatClass;
        this.seatStatus=SeatStatus.AVAILABLE;
    }

    public boolean isAvailable() {
        return SeatStatus.AVAILABLE.equals(this.seatStatus);
    }

    public void reserveSeat() {
        this.seatStatus = SeatStatus.BOOKED;
    }

    public void unReserveSeat() {
        this.seatStatus = SeatStatus.AVAILABLE;
    }

}
