package org.bhupendra.year26.uber.service;

import lombok.AllArgsConstructor;
import org.bhupendra.year26.uber.model.*;
import org.bhupendra.year26.uber.repo.FareRepo;
import org.bhupendra.year26.uber.repo.RideRepo;

/**
 * Used for booking the ride
 */

@AllArgsConstructor
public class RideService {
    private final FareRepo fareRepo;
    private final RideRepo rideRepo;
    private final DriverMatchingService driverMatchingService;

    public Ride requestRide(String fareId, Product product,
                            Location src, Location dst,
                            Rider rider){
        // Contain product, src, dst
        Fare fare = fareRepo.getFare(rider.getId(),fareId);

        if(fare == null){
            throw new RuntimeException("Fare expired, please try again");
        }

        if(!fare.getProduct().getProductType().equals(product.getProductType())){
            throw new RuntimeException("Fare does not match Product type");
        }

        Ride ride =  new Ride(rider,src,dst,product);

        Driver driver = driverMatchingService.findDriver(src,product);

        if(driver == null){
            throw new RuntimeException("Driver not found");
        }

        ride.setDriver(driver);
        ride.setVehicle(driver.getVehicle());

        rideRepo.save(ride);
        return ride;
    }

}
