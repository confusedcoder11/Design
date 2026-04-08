package org.bhupendra.year26.uberSimple.v1.strategy;

import org.bhupendra.year26.uberSimple.v1.Driver;
import org.bhupendra.year26.uberSimple.v1.DriverStatus;
import org.bhupendra.year26.uberSimple.v1.Ride;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;

public class SmartDriverMatching implements DriverMatchingStrategy {

    // highest rating + lest distance

    @Override
    public Driver match(Ride ride, Collection<Driver> drivers) {
        // filter drivers
        List<Driver> filtered = drivers
                .stream()
                .filter(d -> d.getStatus().equals(DriverStatus.ON_LINE))
                .toList();
        return filtered
                .stream()
                .max(Comparator.comparingDouble(
                        driver-> driver.getRating()*10-ride.getPickUp().distanceTo(driver.getLocation())
                ))
                .orElse(null);
    }
}
