package org.bhupendra.lld.airlineManagementSystem.booking;

import lombok.Getter;
import org.bhupendra.lld.airlineManagementSystem.flight.Flight;
import org.bhupendra.lld.airlineManagementSystem.Passenger;
import org.bhupendra.lld.airlineManagementSystem.seat.Seat;

@Getter
public class Booking {
    private String id;
    private Seat seat;
    private Flight flight;
    private Passenger passenger;
    private double price;
    private BookingStatus bookingStatus;

    public Booking(String id, Seat seat, Flight flight,double price,Passenger passenger) {
        this.id = id;
        this.seat = seat;
        this.flight = flight;
        this.passenger = passenger;
        this.price = price;
        this.bookingStatus=BookingStatus.CONFIRMED;
    }

    public void updateBooking(BookingStatus bookingStatus) {
        this.bookingStatus = bookingStatus;
    }
}
