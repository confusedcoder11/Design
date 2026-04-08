package org.bhupendra.year26.carrental.strategy;

import org.bhupendra.year26.carrental.model.Vehicle;

public interface PricingStrategy {
    double calculatePrice(Vehicle vehicle, Long startTime, Long endTime, String distanceInKm);
}
