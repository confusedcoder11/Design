package org.bhupendra.lld.parkingSystem;

import java.util.List;

public class Level {
    private String levelId;
    private List<ParkingSlot> parkingSlots;

    public Level(String id, List<ParkingSlot> parkingSlotList) {
        levelId = id;
        parkingSlots = parkingSlotList;
    }

    public void addSlot(ParkingSlot parkingSlot){
        parkingSlots.add(parkingSlot);
    }

    public List<ParkingSlot> getParkingSlots() {
        return parkingSlots;
    }

    public ParkingSlot getAvailableSlot(VehicleType vehicleType){

        for(ParkingSlot parkingSlot : parkingSlots){
            if(parkingSlot.isFree() && matches(vehicleType,parkingSlot.getSlotType())){
                return parkingSlot;
            }
        }
        return null;
    }


    private boolean matches(VehicleType vt, SlotType st) {
        // Simplified mapping
        switch (vt) {
            case CAR: return st == SlotType.COMPACT || st == SlotType.LARGE;
            case MOTORCYCLE: return st == SlotType.MOTORCYCLE;
            case TRUCK: return st == SlotType.LARGE;
            case HANDICAPPED: return st == SlotType.HANDICAPPED;
            default: return false;
        }
    }
}
