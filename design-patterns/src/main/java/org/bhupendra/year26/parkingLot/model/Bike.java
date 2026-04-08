package org.bhupendra.year26.parkingLot.model;

public class Bike extends Vehicle {

    public Bike(String plateNumber) {
        super(plateNumber, VehicleType.BIKE);
    }

    @Override
    public double getChargePerHour() {
        return 100;
    }
}
