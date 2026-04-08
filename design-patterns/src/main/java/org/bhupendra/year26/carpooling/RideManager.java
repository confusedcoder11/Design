package org.bhupendra.year26.carpooling;

import org.bhupendra.year26.carpooling.strategy.RideSelectionStrategy;

import java.time.Duration;
import java.time.LocalDateTime;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 🧠 What is CopyOnWriteArrayList?

 It is a thread-safe variant.

 How it works:

 Whenever you do:
    list.add(x);
 Internally it:
     Creates a new copy of underlying array
     Modifies new copy
     Replaces reference atomically

 So readers always see consistent snapshot.
 🔥 Why This Is Good For Ride Search ?
     Ride system pattern:
         Many reads (search rides)
         Few writes (offer ride)
         CopyOnWriteArrayList is perfect for:
         Read-heavy, write-light workloads
 * */

public class RideManager {
    Map<String, User> users = new ConcurrentHashMap<>();
    List<Ride> rides = new CopyOnWriteArrayList<>();

    public void createUser(String name, Gender gender, int age) {
        users.put(name, new User(name, gender, age));
    }

    public void addVehicle(String userName, String vehicleName, String plateNumber){
        User user = users.get(userName);
        Vehicle v = new Vehicle(vehicleName,plateNumber,user);
        user.getVehicles().add(v);
    }

    public void offerRide(String userName, String vehicleName, int seatsOpenForSharing, String src, String dest,
                          LocalDateTime startTime, Duration duration){
        User driver = users.get(userName);
        Vehicle vehicle = driver.getVehicles()
                .stream()
                .filter(v -> v.getName().equals(vehicleName))
                .findFirst()
                .orElse(null);

        Ride ride = new Ride(driver, vehicle,seatsOpenForSharing,src, dest,startTime,duration);
        driver.getOfferedRides().add(ride);
        rides.add(ride);
    }

    public Ride selectRide(String userName, String src, String dest, int requiredSeats, RideSelectionStrategy strategy){
        User passenger = users.get(userName);

        List<Ride> matches = rides.stream()
                .filter(ride -> ride.getOrigin().equals(src) && ride.getDestination().equals(dest))
                .filter(ride -> ride.getSeatsAvailable()>=requiredSeats)
                .toList();

        Ride selected = strategy.selectRide(matches);

        if(selected!=null){
            boolean booked = selected.tryReserve(passenger,requiredSeats);
            if(booked){
                passenger.getTakenRides().add(selected);
                return selected;
            }else{
                return null;
            }
        }
        return null;
    }

    public boolean cancelRide(String userName, Ride ride, int seatsToCancel) {
        User passenger = users.get(userName);

        boolean cancelled = ride.cancelSeats(passenger, seatsToCancel);
        if (cancelled) {
            passenger.takenRides.remove(ride);
        }
        return cancelled;
    }

    public void printRideStats() {
        rides.forEach(r ->
                System.out.println(r.getVehicle().name +
                        " Seats Left: " + r.getSeatsAvailable()));
    }

}
