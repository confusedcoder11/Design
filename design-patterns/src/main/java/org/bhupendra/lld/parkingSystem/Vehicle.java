package org.bhupendra.lld.parkingSystem;

abstract class Vehicle {
    private String licenseNumber;
    private VehicleType type;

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

    public abstract double farePerHour() ;
}

class Car extends Vehicle{

    Car(String licenseNumber, VehicleType vehicleType) {
        super(licenseNumber, vehicleType);
    }

    @Override
    public double farePerHour() {
        return 10;
    }
}

class Truck extends Vehicle{

    Truck(String licenseNumber, VehicleType vehicleType) {
        super(licenseNumber, vehicleType);
    }

    @Override
    public double farePerHour() {
        return 20;
    }
}

class MotorCycle extends Vehicle{

    MotorCycle(String licenseNumber, VehicleType vehicleType) {
        super(licenseNumber, vehicleType);
    }

    @Override
    public double farePerHour() {
        return 5;
    }
}

class ElectricCar extends Vehicle{

    ElectricCar(String licenseNumber, VehicleType vehicleType) {
        super(licenseNumber, vehicleType);
    }

    @Override
    public double farePerHour() {
        return 12;
    }
}

class HandiCaped extends Vehicle{

    HandiCaped(VehicleType vehicleType) {
        super("", vehicleType);
    }

    @Override
    public double farePerHour() {
        return 2;
    }
}


enum VehicleType{
    CAR,TRUCK,MOTORCYCLE,ELECTRIC,HANDICAPPED
}
