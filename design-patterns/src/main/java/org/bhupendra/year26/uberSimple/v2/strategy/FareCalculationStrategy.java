package org.bhupendra.year26.uberSimple.v2.strategy;

import org.bhupendra.year26.uberSimple.v2.Location;

public interface FareCalculationStrategy {
    double calculateFare(Location p, Location d);
}
