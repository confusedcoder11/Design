package org.bhupendra.year26.parkingLot.model;

public class Car extends Vehicle {
    public Car(String plateNumber){
        super(plateNumber, VehicleType.CAR);
    }

    @Override
    public double getChargePerHour() {
        return 150;
    }
}
