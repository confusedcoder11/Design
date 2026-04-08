package org.bhupendra.year26.busbookingsystem;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Bus {
    private final String busId;
    private final String source;
    private final String destination;
    private final List<Seat> seats;

    public Bus(String busId, String source, String destination, int seatCount) {
        this.busId = busId;
        this.source = source;
        this.destination = destination;
        this.seats = new ArrayList<>();

        for (int i = 1; i <= seatCount; i++) {
            seats.add(new Seat("S" + i));
        }
    }

    public boolean matches(String src, String dest) {
        return source.equals(src) && destination.equals(dest);
    }

    public Seat getSeat(String seatId) {
        return seats.stream()
                .filter(s -> s.getSeatId().equals(seatId))
                .findFirst()
                .orElse(null);
    }
}
