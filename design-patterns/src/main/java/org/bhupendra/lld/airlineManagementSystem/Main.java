package org.bhupendra.lld.airlineManagementSystem;

import org.bhupendra.lld.airlineManagementSystem.booking.Booking;
import org.bhupendra.lld.airlineManagementSystem.flight.Flight;
import org.bhupendra.lld.airlineManagementSystem.seat.Seat;
import org.bhupendra.lld.airlineManagementSystem.seat.SeatClass;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        AirlineManagementSystem airlineManagementSystem = AirlineManagementSystem.getInstance();

        // Create passengers
        Passenger passenger1 = airlineManagementSystem.addPassenger("John Doe", "", "john@example.com");
        Passenger passenger2 = airlineManagementSystem.addPassenger("John Smith", "", "smith@example.com");

        // Create AirCraft
        AirCraft aircraft1 = airlineManagementSystem.addAirCraft("A001", "Boeing 747", 300);
        AirCraft aircraft2 = airlineManagementSystem.addAirCraft("A002", "Airbus A380", 500);

        // Create flights
        LocalDateTime departureTime1 = LocalDateTime.now().plusDays(1);
        LocalDateTime arrivalTime1 = departureTime1.plusHours(2);
        Flight flight1 = airlineManagementSystem.addFlight("New York", "London", departureTime1, arrivalTime1, aircraft1.getNumber());

        LocalDateTime departureTime2 = LocalDateTime.now().plusDays(3);
        LocalDateTime arrivalTime2 = departureTime2.plusHours(5);
        Flight flight2 = airlineManagementSystem.addFlight("Paris", "Tokyo", departureTime2, arrivalTime2, aircraft2.getNumber());

        // Search flights
        List<Flight> searchResults = airlineManagementSystem.searchFlights("New York", "London", LocalDate.now().plusDays(1));
        System.out.println("Search Results:");
        for (Flight flight : searchResults) {
            System.out.println("Flight: " + flight.getFlightNumber() + " - " + flight.getSource() + " to " + flight.getDestination());
        }

        // Book a flight
        Booking booking = airlineManagementSystem.bookFlight(flight1.getFlightNumber(), passenger1.getUsername(), new Seat("25A", SeatClass.ECONOMY), 100);
        if (booking != null) {
            System.out.println("Booking successful. Booking ID: " + booking.getId());
        } else {
            System.out.println("Booking failed.");
        }

        // Cancel a booking
        airlineManagementSystem.cancelBooking(booking.getId());
        System.out.println("Booking cancelled.");
    }
}
