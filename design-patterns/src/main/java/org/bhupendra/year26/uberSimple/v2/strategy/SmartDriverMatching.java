package org.bhupendra.year26.uberSimple.v2.strategy;

import org.bhupendra.year26.uberSimple.v2.Driver;
import org.bhupendra.year26.uberSimple.v2.DriverStatus;
import org.bhupendra.year26.uberSimple.v2.Ride;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;

public class SmartDriverMatching implements DriverMatchingStrategy {

    // highest rating + lest distance

    @Override
    public List<Driver> rankDrivers(Ride ride, Collection<Driver> drivers) {
        // filter drivers
        List<Driver> filtered = drivers
                .stream()
                .filter(d -> d.getStatus().equals(DriverStatus.ON_LINE))
                .toList();
        return filtered
                .stream()
                .sorted(Comparator.comparingDouble(
                        driver-> driver.getRating()*10-ride.getPickUp().distanceTo(driver.getLocation())
                ))
                .toList()
                .reversed();
    }
}
