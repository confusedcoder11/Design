package org.bhupendra.lld.rideSharingApp.v2;

public class VehicleFactory {
    public static Vehicle createVehicle(String licenseNumber, VehicleType vehicleType) {
        switch (vehicleType) {
            case CAR :return new Car(licenseNumber);
            case ELECTRIC : return new ElectricCar(licenseNumber);
            case MOTORCYCLE :return  new MotorCycle(licenseNumber);
            default : throw new IllegalArgumentException("Invalid vehicle type");
        }
    }
}
