package org.bhupendra.year26.carrental.model;

public class VehicleFactory {
    public static Vehicle create(VehicleType type, String plateNumber, double pricePerKm, double pricePerHour) {

        return switch (type){
            case SEDAN -> new Sedan(plateNumber,pricePerKm,pricePerHour);
            case SUV -> new Suv(plateNumber,pricePerKm,pricePerHour);
        };

    }
}
