package org.bhupendra.year26.uberSimple.v2;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class DriverRepo {
    private final Map<String, Driver> drivers= new HashMap<>();

    public Driver findById(String driverId){
        return drivers.get(driverId);
    }
    public void save(Driver d){
        drivers.put(d.getId(),d);
    }

    public Collection<Driver> getAllDrivers() {
        return drivers.values();
    }
}
