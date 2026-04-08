package org.bhupendra.year26.carrental.strategy;

import org.bhupendra.year26.carrental.model.Vehicle;

import java.util.List;

public interface BookingStrategy {
    Vehicle bookVehicle(List<Vehicle> vehicles);
}
