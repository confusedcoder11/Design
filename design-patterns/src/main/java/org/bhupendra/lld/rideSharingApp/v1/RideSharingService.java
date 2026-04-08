package org.bhupendra.lld.rideSharingApp.v1;

import java.util.ArrayList;
import java.util.List;

public class RideSharingService {
    //Matching Service
    private List<Captain> captains = new ArrayList<Captain>();
    private List<Rider> riders =new ArrayList<>();

    public void addCaptains(Captain captain) {
        captains.add(captain);
    }

    public void addRiders(Rider rider) {
        riders.add(rider);
    }

    // Book ride
    public void bookRide(Rider rider,Double distance) {
        // corner case
        if(captains.isEmpty()){
            System.out.println("No captains found for "+rider.getName());
            return;
        }
        // find the neared captain
        // Brute force
        Captain nearestCaptain = null;
        double minDistance = Double.MAX_VALUE;
        for (Captain captain : captains) {
            Double calculatedDistance=calculateDistance(rider.getLocation(),captain.getLocation());
            if(calculatedDistance<minDistance){
                minDistance=calculatedDistance;
                nearestCaptain=captain;
            }
        }
        // Fare caluclation
        Double expectedFare= calculateFare(nearestCaptain.getVehicle(),distance);

        // Show the price to both driver and rider

        System.out.println("Ride booked for "+rider.getName() + " with driver "+nearestCaptain.getName()+" with fare "+expectedFare);
        System.out.println("Captain "+nearestCaptain.getName()+ " is on its way to pick you up");
    }

    private Double calculateDistance(Location location1, Location location2) {
        // Haversine formula to calculate distance between two points on the earth
        // Euclidean Formula
        double lat1 = location1.getLatitude();
        double lon1 = location1.getLongitude();

        double lat2 = location2.getLatitude();
        double lon2 = location2.getLongitude();

        double dLat =(Math.toRadians(lat2 - lat1));
        double dLon = Math.toRadians(lon2 - lon1);

        return Math.sqrt(dLat*dLat+dLon*dLon);
    }

    private Double calculateFare(Vehicle vehicle, Double distance) {
        return switch (vehicle.getVehicleType()) {
            case ELECTRIC -> distance * 28;
            case CAR -> distance * 30;
            case MOTORCYCLE -> distance * 10;
            default -> 8.0;
        };
    }
}
