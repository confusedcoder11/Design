package org.bhupendra.year26.carpooling.strategy;

import org.bhupendra.year26.carpooling.Ride;

import java.util.List;

public class PreferredVehicleStrategy implements RideSelectionStrategy{

    private String preferredVehicle;

    public PreferredVehicleStrategy(String preferredVehicle) {
        this.preferredVehicle = preferredVehicle;
    }

    @Override
    public Ride selectRide(List<Ride> rides) {
        return rides.stream()
                .filter(r -> r.getVehicle().getName().equalsIgnoreCase(preferredVehicle))
                .findFirst()
                .orElse(null);
    }
}