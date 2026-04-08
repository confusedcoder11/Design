package org.bhupendra.lld.rideSharingApp.v1;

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
}

class Car extends Vehicle{

    Car(String licenseNumber, VehicleType vehicleType) {
        super(licenseNumber, vehicleType);
    }
}

class MotorCycle extends Vehicle{

    MotorCycle(String licenseNumber, VehicleType vehicleType) {
        super(licenseNumber, vehicleType);
    }
}

class ElectricCar extends Vehicle{

    ElectricCar(String licenseNumber, VehicleType vehicleType) {
        super(licenseNumber, vehicleType);
    }
}

class HandiCaped extends Vehicle{

    HandiCaped(VehicleType vehicleType) {
        super("", vehicleType);
    }
}


enum VehicleType{
    CAR,MOTORCYCLE,ELECTRIC,HANDICAPPED
}
