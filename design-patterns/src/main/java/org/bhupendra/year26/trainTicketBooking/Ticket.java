package org.bhupendra.year26.trainTicketBooking;

import lombok.Getter;

import java.util.List;
import java.util.UUID;

@Getter
public class Ticket {
    private final String pnr;
    private final String trainNumber;
    private final List<Seat> seats;

    public Ticket(String trainNumber, List<Seat> seats) {
        this.pnr = UUID.randomUUID().toString();
        this.trainNumber = trainNumber;
        this.seats = seats;
    }

    @Override
    public String toString() {
        return "PNR=" + pnr + ", Train=" + trainNumber +
                ", Seats=" + seats.stream().map(Seat::getSeatNumber).toList();
    }
}

