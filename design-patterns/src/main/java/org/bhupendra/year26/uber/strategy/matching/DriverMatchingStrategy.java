package org.bhupendra.year26.uber.strategy.matching;

import org.bhupendra.year26.uber.model.Driver;
import org.bhupendra.year26.uber.model.Location;

import java.util.List;

public interface DriverMatchingStrategy {

    public Driver findDriver(List<Driver> drivers, Location src);
}
