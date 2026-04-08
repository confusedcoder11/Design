package org.bhupendra.year26.carpooling.strategy;

import org.bhupendra.year26.carpooling.Ride;

import java.util.Comparator;
import java.util.List;

public class LowestDurationStrategy implements RideSelectionStrategy{
    @Override
    public Ride selectRide(List<Ride> rides) {
        return rides.stream()
                .min(Comparator.comparing(Ride::getDuration))
                .orElse(null);
    }
}
