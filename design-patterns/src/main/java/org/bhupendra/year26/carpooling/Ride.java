package org.bhupendra.year26.carpooling;

import lombok.Getter;
import lombok.Setter;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Getter
public class Ride {
    private User driver;
    private Vehicle vehicle;
    private String origin;
    private String destination;
    private LocalDateTime startTime;
    private Duration duration;


    private final AtomicInteger seatsAvailable;
    private final ConcurrentHashMap<User, Integer> bookings = new ConcurrentHashMap<>();


    public Ride(User driver, Vehicle vehicle, int seatsAvailable,
                String origin, String destination,
                LocalDateTime startTime, Duration duration) {
        this.driver = driver;
        this.vehicle = vehicle;
        this.seatsAvailable = new AtomicInteger(seatsAvailable);
        this.origin = origin;
        this.destination = destination;
        this.startTime = startTime;
        this.duration = duration;
    }

    public LocalDateTime getEndTime(){
        return startTime.plus(duration);
    }

    public int getSeatsAvailable(){
        return seatsAvailable.get();
    }

    public boolean tryReserve(User passenger,int seatCount){
        while(true){
            int currentAvailable = seatsAvailable.get();
            if(currentAvailable<seatCount) return false;
            if(seatsAvailable.compareAndSet(currentAvailable,currentAvailable-seatCount)){
                bookings.merge(passenger,seatCount,Integer::sum);
                return true;
            }
        }
    }

    public boolean cancelSeats(User passenger, int seatsToCancel) {

        Integer bookedSeats = bookings.get(passenger);

        if (bookedSeats == null || bookedSeats < seatsToCancel) {
            return false; // invalid cancellation
        }

        // Update booking map first
        bookings.compute( passenger , (user,oldSeats)->{
                    if(seatsToCancel==oldSeats){
                        return null;
                    }
                    return oldSeats-seatsToCancel;
                }
        );
        // Add seats back atomically
        seatsAvailable.addAndGet(seatsToCancel);

        return true;
    }
}
