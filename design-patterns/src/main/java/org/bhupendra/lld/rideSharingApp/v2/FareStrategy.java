package org.bhupendra.lld.rideSharingApp.v2;

public interface FareStrategy {
    double fareCalc(Vehicle vehicle,Double distance);
}


class StandardFareStrategy implements FareStrategy {

    @Override
    public double fareCalc(Vehicle vehicle, Double distance) {
        return vehicle.farePerKm() * distance;
    }
}

class SharedFareStrategy implements FareStrategy{

    @Override
    public double fareCalc(Vehicle vehicle, Double distance) {
        return vehicle.farePerKm()*distance*0.6;
    }
}

class LuxuryFareStrategy implements FareStrategy{

    @Override
    public double fareCalc(Vehicle vehicle, Double distance) {
        return vehicle.farePerKm()*distance*1.3;
    }
}

