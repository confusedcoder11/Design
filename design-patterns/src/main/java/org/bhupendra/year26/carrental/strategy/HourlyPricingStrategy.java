package org.bhupendra.year26.carrental.strategy;


import org.bhupendra.year26.carrental.model.Vehicle;

public class HourlyPricingStrategy implements PricingStrategy {
    @Override
    public double calculatePrice(Vehicle vehicle, Long startTime, Long endTime,
                                 String distanceInKm) {
        Long diff = (endTime - startTime)/(1000*60*60);
        double perHrCharge = vehicle.getPricePerHour();
        return diff*perHrCharge;
    }
}
