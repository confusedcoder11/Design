package org.bhupendra.year26.trainTicketBooking.waitingListFeature;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;


@Getter
public class Ticket {
    private final String pnr = UUID.randomUUID().toString();
    private final String trainNumber;
    private final List<Seat> seats;
    @Setter
    private boolean active=true;

    public Ticket(String trainNumber, List<Seat> seats) {
        this.trainNumber = trainNumber;
        this.seats = seats;
    }

    @Override
    public String toString() {
        return "PNR=" + pnr +
                ", Train=" + trainNumber +
                ", Seats=" + seats.stream().map(Seat::getSeatNumber).toList();
    }

    public void cancel() {
        this.active=false;
    }
}

