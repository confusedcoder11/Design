package org.bhupendra.year26.uber.model;


import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
public class Ride {
    private String id;
    @Setter
    private Driver driver;
    private Rider rider;
    private Location src;
    private Location dest;
    private Product product;
    @Setter
    private Vehicle vehicle;
    @Setter
    private RideStatus rideStatus;

    public Ride(Rider rider, Location src, Location dest, Product product) {
        this.id = UUID.randomUUID().toString();
        this.rider = rider;
        this.src = src;
        this.dest = dest;
        this.product = product;
    }

}
