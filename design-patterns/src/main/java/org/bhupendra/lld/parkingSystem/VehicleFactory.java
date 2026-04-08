package org.bhupendra.lld.parkingSystem;

public class VehicleFactory {
    public static Vehicle createVehicle(String licenseNumber, VehicleType vehicleType) {
        switch (vehicleType) {
            case CAR :return new Car(licenseNumber, vehicleType);
            case TRUCK :  return new Truck(licenseNumber, vehicleType);
            case ELECTRIC : return new ElectricCar(licenseNumber, vehicleType);
            case MOTORCYCLE :return  new MotorCycle(licenseNumber, vehicleType);
            case HANDICAPPED :return  new HandiCaped(vehicleType);
            default : throw new IllegalArgumentException("Invalid vehicle type");
        }
    }
}
