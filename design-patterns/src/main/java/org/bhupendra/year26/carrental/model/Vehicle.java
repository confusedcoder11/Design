package org.bhupendra.year26.carrental.model;

import lombok.Getter;
import lombok.Setter;

import java.util.concurrent.atomic.AtomicBoolean;

@Getter
@Setter
public abstract class Vehicle {
    private VehicleType type;
    private String plateNumber;
    private double pricePerKm;
    private double pricePerHour;
    private VehicleAvailabilityStatus status;
    private long bookingCount;

    private final AtomicBoolean isBooked = new AtomicBoolean(false);

    public Vehicle(VehicleType type, String plateNumber, double pricePerKm, double pricePerHour) {
        this.type = type;
        this.plateNumber = plateNumber;
        this.pricePerKm = pricePerKm;
        this.pricePerHour = pricePerHour;
        this.status = VehicleAvailabilityStatus.AVAILABLE;
        this.bookingCount = 0;
    }

    public void incrementBookingCount(){
        this.bookingCount++;
    }


}
