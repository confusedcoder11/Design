package org.bhupendra.year26.uber.service;

import org.bhupendra.year26.uber.model.Driver;
import org.bhupendra.year26.uber.model.Location;
import org.bhupendra.year26.uber.repo.DriverRepo;

public class DriverService {
    private final DriverRepo driverRepo;

    public DriverService(DriverRepo driverRepo) {
        this.driverRepo = driverRepo;
    }

    public void registerDriver(Driver driver) {
        driverRepo.save(driver);
    }

    public void updateDriverLocation(String driverId, Location location) {
        Driver driver = driverRepo.getDriver(driverId);
        if (driver == null) {
            throw new RuntimeException("Driver with id " + driverId + " not found");
        }
        driver.updateLocation(location);
    }
}
