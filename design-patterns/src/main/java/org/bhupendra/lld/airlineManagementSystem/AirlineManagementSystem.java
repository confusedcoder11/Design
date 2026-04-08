package org.bhupendra.lld.airlineManagementSystem;


import org.bhupendra.lld.airlineManagementSystem.booking.Booking;
import org.bhupendra.lld.airlineManagementSystem.booking.BookingManager;
import org.bhupendra.lld.airlineManagementSystem.flight.Flight;
import org.bhupendra.lld.airlineManagementSystem.flight.FlightSearch;
import org.bhupendra.lld.airlineManagementSystem.payment.Payment;
import org.bhupendra.lld.airlineManagementSystem.payment.PaymentProcessor;
import org.bhupendra.lld.airlineManagementSystem.seat.Seat;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class AirlineManagementSystem {

    private Map<String,Flight> flights;
    private Map<String,Passenger> passengers;
    private Map<String,AirCraft> airCrafts;

    private BookingManager bookingManager;
    private FlightSearch flightSearch;
    private PaymentProcessor paymentProcessor;



    private static volatile AirlineManagementSystem airlineManagementSystem;

    private AirlineManagementSystem() {
        flights = new HashMap<String,Flight>();
        passengers =  new HashMap<>();
        airCrafts = new HashMap<>();
        paymentProcessor = PaymentProcessor.getInstance();
        bookingManager = BookingManager.getInstance();
        flightSearch = new FlightSearch();
    }

    public static AirlineManagementSystem getInstance() {
        if (airlineManagementSystem == null) {
            synchronized (AirlineManagementSystem.class) {
                if (airlineManagementSystem == null) {
                    airlineManagementSystem = new AirlineManagementSystem();
                }
            }
        }
        return airlineManagementSystem;
    }


    public Passenger addPassenger(String username,String name,String email) {
        Passenger passenger = new Passenger(username,name,email);
        this.passengers.put(passenger.getUsername(), passenger);
        return passenger;
    }

    public AirCraft addAirCraft(String number,String model,int numberOfSeats) {
        AirCraft airCraft = new AirCraft(number,model,numberOfSeats);
        this.airCrafts.put(airCraft.getNumber(), airCraft);
        return airCraft;
    }

    public Flight addFlight(String source, String destination, LocalDateTime departure,
                            LocalDateTime arrival, String aircraftNumber) {
        AirCraft aircraft = airCrafts.get(aircraftNumber);
        Flight flight = new Flight(aircraft,source, destination, departure, arrival);
        flights.put(flight.getFlightNumber(), flight);
        flightSearch.addFlight(flight);
        return flight;
    }

    public List<Flight> searchFlights(String source, String destination, LocalDate date) {
        return flightSearch.searchFlights(source,destination,date);
    }

    public Booking bookFlight(String flightNumber,String passengerUsername,Seat seat, double price) {
        Flight flight = flights.get(flightNumber);
        Passenger passenger = passengers.get(passengerUsername);
        return bookingManager.createBooking(flight,seat,passenger,price);
    }

    public void cancelBooking(String bookingNumber) {
        bookingManager.cancelBooking(bookingNumber);
    }
}
