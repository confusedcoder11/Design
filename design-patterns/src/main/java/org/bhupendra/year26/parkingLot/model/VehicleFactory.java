package org.bhupendra.year26.parkingLot.model;

public class VehicleFactory {
    public static Vehicle createVehicle(String plateNumber, VehicleType type){
        switch(type){
            case CAR -> {
                return new Car(plateNumber);
            }
            case BIKE -> {
                return new Bike(plateNumber);
            }
            default ->
                throw new RuntimeException("Invalid vehicle type found");
        }
    }
}
