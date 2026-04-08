package org.bhupendra.lld.parkingSystem;

public interface ChargeStrategy {
    double fareCalc(Vehicle vehicle, Double hours);
}


class StandardChargeStrategy implements ChargeStrategy {

    @Override
    public double fareCalc(Vehicle vehicle, Double hours) {
        return vehicle.farePerHour() * hours;
    }
}

class BusyHourChargeStrategy implements ChargeStrategy{

    @Override
    public double fareCalc(Vehicle vehicle, Double hours) {
        return vehicle.farePerHour()*hours*1.6;
    }
}

class LuxuryChargeStrategy implements ChargeStrategy{

    @Override
    public double fareCalc(Vehicle vehicle, Double hours) {
        return vehicle.farePerHour()*hours*1.3;
    }
}

