package org.bhupendra.year26.carrental.strategy;

import org.bhupendra.year26.carrental.model.Vehicle;

import java.util.Comparator;
import java.util.List;

public class LeastBookedVehicleAssigningStrategy implements BookingStrategy{
    @Override
    public Vehicle bookVehicle(List<Vehicle> vehicles) {
        List<Vehicle> sortedVehicles = vehicles.stream()
                .sorted(Comparator.comparingLong(Vehicle::getBookingCount))
                .toList();
        for (Vehicle vehicle : sortedVehicles) {
            // Attempt to atomically set isBooked from false to true
            if(vehicle.getIsBooked().compareAndSet(false, true)) {
                // Successfully booked
                return vehicle;
            }
            // else, this vehicle is already booked, try next
        }
        // No vehicle could be booked
        return null;
    }
}
