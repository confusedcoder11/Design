package org.bhupendra.year26.uberSimple.v2;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.UUID;

@Getter
@ToString
public class Ride {
    private String rideId;
    private Rider rider;
    @ToString.Exclude
    private Driver driver;
    @Setter
    private RideStatus status;
    @Setter
    private double fare;
    private Location pickUp;
    @Setter
    private Location dropOff;

    public Ride(Rider r, Location p, Location d){
        this.rideId= UUID.randomUUID().toString();
        this.rider=r;
        this.status= RideStatus.CREATED;
        this.pickUp=p;
        this.dropOff=d;
    }

    public synchronized void assignDriver(Driver d){
        this.driver=d;
        this.status= RideStatus.DRIVER_ASSIGNED;
    }

}
