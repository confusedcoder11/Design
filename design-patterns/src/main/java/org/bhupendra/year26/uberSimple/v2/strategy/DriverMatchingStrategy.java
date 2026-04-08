package org.bhupendra.year26.uberSimple.v2.strategy;

import org.bhupendra.year26.uberSimple.v2.Driver;
import org.bhupendra.year26.uberSimple.v2.Ride;

import java.util.Collection;
import java.util.List;

public interface DriverMatchingStrategy {
    List<Driver> rankDrivers(Ride ride, Collection<Driver> drivers);
}
