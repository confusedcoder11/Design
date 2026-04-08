package org.bhupendra.year26.uber.model;

import lombok.Getter;

import java.util.concurrent.atomic.AtomicBoolean;

@Getter
public class Driver {

    private String id;
    private String name;
    private Vehicle vehicle;
    private Location location;
    private AtomicBoolean isAvailable;
    private double rating;

    public Driver(String id, String name, Vehicle vehicle, Location location, boolean isAvailable, double rating) {
        this.id = id;
        this.name = name;
        this.vehicle = vehicle;
        this.location = location;
        this.isAvailable = new AtomicBoolean(isAvailable);
        this.rating = rating;
    }


    public boolean isAvailable() {
        return isAvailable.get();
    }

//    Thread safe
    public boolean markUnavailable() {
        return isAvailable.compareAndSet(true, false);
    }

    public void updateLocation(Location location) {
        this.location = location;
    }
}
