package org.bhupendra.year26.uberSimple.v1.strategy;

import org.bhupendra.year26.uberSimple.v1.Driver;
import org.bhupendra.year26.uberSimple.v1.Ride;

import java.util.Collection;

public interface DriverMatchingStrategy {
    Driver match(Ride ride, Collection<Driver> drivers);
}
