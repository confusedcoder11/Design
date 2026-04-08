package org.bhupendra.year26.uberSimple.v1.strategy;

import org.bhupendra.year26.uberSimple.v1.Location;

public class BusyHoursFareCalculationStrategy implements FareCalculationStrategy {
    @Override
    public double calculateFare(Location p, Location d) {
        // let's assume per km fare 15
        int perKmFare=15;
        return p.distanceTo(d) * perKmFare+30;
    }
}
