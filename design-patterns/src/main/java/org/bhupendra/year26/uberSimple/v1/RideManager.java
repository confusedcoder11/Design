package org.bhupendra.year26.uberSimple.v1;

import org.bhupendra.year26.uberSimple.v1.strategy.DriverMatchingStrategy;
import org.bhupendra.year26.uberSimple.v1.strategy.FareCalculationStrategy;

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

        Driver driver = matchingStrategy.match(ride, driverRepo.getAllDrivers());

        if (driver == null) {
            throw new RuntimeException("No drivers available");
        }

        synchronized(driver){
            if (!driver.isAvailable()) {
                throw new RuntimeException("Driver already booked");
            }
            ride.assignDriver(driver);
            driver.assignRide(ride);
        }
        rideRepo.save(ride);
        return ride;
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
