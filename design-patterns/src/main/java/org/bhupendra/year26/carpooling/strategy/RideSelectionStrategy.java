package org.bhupendra.year26.carpooling.strategy;

import org.bhupendra.year26.carpooling.Ride;

import java.util.List;

public interface RideSelectionStrategy {
    Ride selectRide(List<Ride> rides);
}
