package org.bhupendra.year26.uber.strategy.pricing;

import org.bhupendra.year26.uber.model.Location;

import java.time.LocalTime;

import static java.time.LocalTime.now;

public class NightTimePricing implements PricingStrategy {

    @Override
    public double calculateFare(Location src, Location dest) {
        LocalTime currentTime = now();

        boolean isNight =
                currentTime.isAfter(LocalTime.of(21,00))
                && currentTime.isBefore(LocalTime.of(6,00));


        if(isNight){
            return 35.0;
        }
        return 0.0;
    }
}
