package org.bhupendra.year26.carpooling.strategy;

import org.bhupendra.year26.carpooling.Ride;

import java.util.Comparator;
import java.util.List;

public class MostVacantStrategy  implements RideSelectionStrategy{
    @Override
    public Ride selectRide(List<Ride> rides) {
        return rides
                .stream()
                .max(Comparator.comparing(Ride::getSeatsAvailable))
                .orElse(null);
    }
}

