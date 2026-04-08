package org.bhupendra.lld.airlineManagementSystem.flight;

import lombok.Getter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
public class FlightSearch {
    private List<Flight> flights;

    public FlightSearch() {
        flights = new ArrayList<>();
    }

    public void addFlight(Flight flight) {
        flights.add(flight);
    }

    public List<Flight> searchFlights(String source, String destination, LocalDate date) {
        return flights.stream().filter(f -> f.getSource().equals(source) && f.getDestination().equals(destination)
        && f.getDepartureTime().toLocalDate().equals(date)).toList();
    }
}
