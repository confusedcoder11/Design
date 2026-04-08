package org.bhupendra.year26.parkingLot.model;

import lombok.Getter;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
public class Floor {
    private final String number;
    private final Map<String, ParkingSlot> parkingSlots;

    public Floor(String floorNumber){
        this.number=floorNumber;
        this.parkingSlots = new HashMap<>();
    }

    public ParkingSlot findAvailableSpot(VehicleType type){
        for(ParkingSlot parkingSlot : this.parkingSlots.values()){
            if(parkingSlot.getType().equals(type) && parkingSlot.tryOccupy()){
                return parkingSlot;
            }
        }
        return null;
    }

    public void addSlots(List<ParkingSlot> slots){
        for(ParkingSlot slot : slots){
            parkingSlots.put(slot.getSlotId(),slot);
        }
    }

    public void addSlot(ParkingSlot slot){
        parkingSlots.put(slot.getSlotId(),slot);
    }

}
