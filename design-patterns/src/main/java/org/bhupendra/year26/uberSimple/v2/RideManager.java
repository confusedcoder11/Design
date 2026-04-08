package org.bhupendra.year26.uberSimple.v2;

import org.bhupendra.year26.uberSimple.v2.strategy.DriverMatchingStrategy;
import org.bhupendra.year26.uberSimple.v2.strategy.FareCalculationStrategy;

import java.util.List;

public class RideManager {

    DriverRepo driverRepo;
    RideRepo rideRepo;
    DriverMatchingStrategy matchingStrategy;
    FareCalculationStrategy fareStrategy;

    public RideManager(DriverRepo driverRepo,
                       RideRepo rideRepo,
                       DriverMatchingStrategy matchingStrategy,
                       FareCalculationStrategy fareStrategy) {
        this.driverRepo=driverRepo;
        this.rideRepo=rideRepo;
        this.matchingStrategy=matchingStrategy;
        this.fareStrategy=fareStrategy;
    }


    public Ride requestRide(Rider rider, Location pickUp, Location dropOff) {
        Ride ride = new Ride(rider,pickUp,dropOff);

        List<Driver> rankedDrivers = matchingStrategy.rankDrivers(ride, driverRepo.getAllDrivers());

        if (rankedDrivers.isEmpty()) {
            throw new RuntimeException("No drivers available");
        }
        for (Driver driver : rankedDrivers) {
            synchronized(driver){
                if (driver.isAvailable()){
                    ride.assignDriver(driver);
                    driver.assignRide(ride);
                    rideRepo.save(ride);
                    return ride;
                }
            }
        }
        throw new RuntimeException("No drivers available");
    }

    public void completeRide(String rideId, double rating) {
        Ride ride = rideRepo.findById(rideId);
        double fare = fareStrategy.calculateFare(ride.getPickUp(), ride.getDropOff());
        ride.setFare(fare);
        ride.setStatus(RideStatus.COMPLETED);

        Driver driver = ride.getDriver();

        driver.completeRide();
        driver.updateRating(rating);

        rideRepo.save(ride);
        driverRepo.save(driver);
    }
}
