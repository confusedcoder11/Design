package org.bhupendra.year26.parkingLot.model;


import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public abstract class Vehicle {
    private final String plateNumber;
    private final VehicleType type;

    public abstract double getChargePerHour();
}
