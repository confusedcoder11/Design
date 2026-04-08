package org.bhupendra.year26.uber.service;

import lombok.AllArgsConstructor;
import org.bhupendra.year26.uber.model.Driver;
import org.bhupendra.year26.uber.model.Location;
import org.bhupendra.year26.uber.model.Product;
import org.bhupendra.year26.uber.repo.DriverRepo;
import org.bhupendra.year26.uber.strategy.matching.DriverMatchingStrategy;

import java.util.List;


@AllArgsConstructor
public class DriverMatchingService {

    private final DriverRepo driverRepo;
    private final DriverMatchingStrategy driverMatchingStrategy;

    public Driver findDriver(Location src, Product product) {
        List<Driver> nearbyDrivers =
                driverRepo.getNearbyDrivers(src,2.0);
        // few drivers are providing diffent type of service so we need to filter
        List<Driver> filtered =
                nearbyDrivers
                        .stream()
                        .filter(
                                driver ->
                                        driver.getVehicle().getServices().contains(product))
                        .toList();
        return driverMatchingStrategy.findDriver(filtered, src);
    }
}
