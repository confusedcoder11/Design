package org.bhupendra.year26.uberSimple.v2;

import java.util.HashMap;
import java.util.Map;

public class RideRepo {
    private final Map<String, Ride> rides= new HashMap<>();

    public Ride findById(String rideId){
        return rides.get(rideId);
    }
    public void save(Ride ride){
        rides.put(ride.getRideId(),ride);
    }
}
