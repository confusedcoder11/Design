package org.bhupendra.year26.carrental.model;

public class Suv extends Vehicle {
    public Suv(String plateNumber, double pricePerKm, double pricePerHour) {
        super(VehicleType.SUV, plateNumber, pricePerKm, pricePerHour);
    }
}
