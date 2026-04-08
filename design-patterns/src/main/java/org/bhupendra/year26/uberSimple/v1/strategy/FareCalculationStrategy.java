package org.bhupendra.year26.uberSimple.v1.strategy;

import org.bhupendra.year26.uberSimple.v1.Location;

public interface FareCalculationStrategy {
    double calculateFare(Location p, Location d);
}
