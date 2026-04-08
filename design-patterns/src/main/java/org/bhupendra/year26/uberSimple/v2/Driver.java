package org.bhupendra.year26.uberSimple.v2;

import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public class Driver extends User {
    @ToString.Exclude
    private Ride currentRide;
    private DriverStatus status;
    private double rating;
    private int totalRides;
    private Location location;

    Driver(String id, String name, Location l, double rating) {
        super(id, name);
        this.location=l;
        this.rating=rating;
        this.totalRides=0;
    }


    public synchronized void goOnline() {
        this.status= DriverStatus.ON_LINE;
    }

    public synchronized void goOffline() {
        this.status= DriverStatus.OFF_LINE;
    }


    public synchronized void assignRide(Ride ride) {
        this.currentRide=ride;
        this.status= DriverStatus.ON_RIDE;
    }

    public synchronized void completeRide() {
        this.currentRide=null;
        this.status= DriverStatus.ON_LINE;
        this.totalRides+=1;
    }

    public synchronized void updateRating(double rating) {
        this.rating= (this.totalRides*this.rating+rating)/(this.totalRides+1);
    }

    public synchronized boolean isAvailable() {
        return this.status.equals(DriverStatus.ON_LINE);
    }
}
