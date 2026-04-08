package org.bhupendra.lld.rideSharingApp.v2;

abstract class Vehicle {
    private final String licenseNumber;
    private final VehicleType type;

    Vehicle(String lNo, VehicleType vehicleType) {
        licenseNumber = lNo;
        type = vehicleType;
    }

    VehicleType getVehicleType() {
        return type;
    }

    String getLicenseNumber() {
        return licenseNumber;
    }

    public abstract Double farePerKm();


}

class Car extends Vehicle{

    Car(String licenseNumber) {
        super(licenseNumber, VehicleType.CAR);
    }

    @Override
    public Double farePerKm() {
        return 20.0;
    }
}

class MotorCycle extends Vehicle{

    MotorCycle(String licenseNumber) {
        super(licenseNumber, VehicleType.MOTORCYCLE);
    }

    @Override
    public Double farePerKm() {
        return 14.0;
    }
}

class ElectricCar extends Vehicle{

    ElectricCar(String licenseNumber) {
        super(licenseNumber, VehicleType.ELECTRIC);
    }

    @Override
    public Double farePerKm() {
        return 19.0;
    }
}


enum VehicleType{
    CAR,MOTORCYCLE,ELECTRIC
}
