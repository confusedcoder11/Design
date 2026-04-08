package org.bhupendra.lld.rideSharingApp.v2;

import java.util.ArrayList;
import java.util.List;


// Mediator between Ride, Rider & Captain

public class RideMatchingService {

    List<Captain> availableCaptains=new ArrayList<>();

    public void addCaptain(Captain captain) {
        availableCaptains.add(captain);
    }

    public void requestRide(Rider rider, double distance,FareStrategy fareStrategy) throws InterruptedException {
        // Base case
        if(availableCaptains.isEmpty()){
            // here except just returning we can notify the rider
            rider.notify("No available captains found");
            return;
        }

        // find the neared driver available
        Captain captain = findNearedDriver(rider.getLocation());

        // Assume driver accepted
        // Create ride object
        Ride ride=new Ride(rider,captain,distance,fareStrategy);
        availableCaptains.remove(captain);
        ride.calculateFare();

        rider.notify("%s : Ride scheduled with fare Rs %s".formatted(rider.getName(),ride.getFare()));
        captain.notify("%s : You have new ride request with fare %s for distance %s".formatted(captain.getName(),ride.getFare(),distance));

        // after some time reached pick up location
        Thread.sleep(2000);
        //Now is ride started
        ride.updateRideStatus(RideStatus.STARTED);

        // now after some time ride completed
        Thread.sleep(2000);
        ride.updateRideStatus(RideStatus.COMPLETED);
        availableCaptains.add(captain);

        return;
    }

    private Captain findNearedDriver(Location riderLocation) {
        Captain nearestCaptain = null;
        Double nearestDistance = Double.MAX_VALUE;
        for (Captain captain : availableCaptains) {
            Location captainLocation = captain.getLocation();
            Double currentCaptainDistance=captainLocation.calculateDistance(riderLocation);
            if(currentCaptainDistance<nearestDistance){
                nearestCaptain = captain;
                nearestDistance = currentCaptainDistance;
            }
        }
        return nearestCaptain;
    }
}
