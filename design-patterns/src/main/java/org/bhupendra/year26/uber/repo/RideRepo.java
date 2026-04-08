package org.bhupendra.year26.uber.repo;

import org.bhupendra.year26.uber.model.Ride;

import java.util.HashMap;
import java.util.Map;

public class RideRepo {
    private final Map<String, Ride> rides = new HashMap<>();

    public Ride getRide(String rideId) {
        return rides.get(rideId);
    }

    public void save(Ride ride) {
        rides.put(ride.getId(), ride);
    }
}
