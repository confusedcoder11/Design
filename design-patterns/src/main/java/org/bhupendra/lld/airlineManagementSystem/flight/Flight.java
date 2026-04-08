package org.bhupendra.lld.airlineManagementSystem.flight;

import lombok.Getter;
import org.bhupendra.lld.airlineManagementSystem.AirCraft;
import org.bhupendra.lld.airlineManagementSystem.seat.Seat;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Getter
public class Flight {
    private String flightNumber;
    private AirCraft airCraft;
    private String source;
    private String destination;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private FlightStatus flightStatus;
    private Map<String, Seat> seatMap;

    public Flight(AirCraft airCraft, String source, String destination,LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.flightNumber = UUID.randomUUID().toString();
        this.airCraft = airCraft;
        this.source = source;
        this.destination = destination;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.flightStatus = FlightStatus.ON_TIME;
        seatMap = new HashMap<>();
    }

    public boolean isSeatAvailable(String seatNo) {
        if (seatMap.containsKey(seatNo)) {
            return seatMap.get(seatNo).isAvailable();
        }
        return false;
    }
    public void reserveSeat(String seatNo) {
        Seat seat = seatMap.get(seatNo);
        if(seat == null) {
            throw new RuntimeException("Seat not found");
        }
        seat.reserveSeat();
    }

    public void unReserveSeat(String seatNo) {
        Seat seat = seatMap.get(seatNo);
        if(seat == null) {
            throw new RuntimeException("Seat not found");
        }
        seat.unReserveSeat();
    }
}
