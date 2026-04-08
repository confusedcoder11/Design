package org.bhupendra.year26.parkingLot.model;

import org.bhupendra.year26.parkingLot.ParkingLot;

import static org.bhupendra.year26.parkingLot.model.GateType.ENTRY;

public class EntryGate extends Gate {
    public EntryGate(String id) {
        super(id);
    }
    @Override
    public GateType getGateType() {
        return ENTRY;
    }

    public Ticket parkVehicle(Vehicle vehicle,Long entryTime) {
        return ParkingLot.getInstance().parkVehicle(vehicle,entryTime);
    }
}
