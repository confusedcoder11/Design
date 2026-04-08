package org.bhupendra.year26.uber.repo;

import org.bhupendra.year26.uber.model.Driver;
import org.bhupendra.year26.uber.model.Location;

import java.util.HashMap;
import java.util.List;
import java.util.Map;



public class DriverRepo {
    private final Map<String, Driver> drivers = new HashMap<>();

    public void save(Driver driver) {
        drivers.put(driver.getId(), driver);
    }

    public Driver getDriver(String id) {
        return drivers.get(id);
    }

    public List<Driver> getNearbyDrivers(Location source, double radius) {
        return drivers.values()
                .stream()
                .filter(driver -> driver.isAvailable()
                && source.toLocation(driver.getLocation())<=radius)
                .toList();
    }



}
