package org.bhupendra.year26.carrental.model;

public class Sedan extends Vehicle {
    public Sedan(String plateNumber, double pricePerKm, double pricePerHour) {
        super(VehicleType.SEDAN, plateNumber, pricePerKm, pricePerHour);
    }
}
