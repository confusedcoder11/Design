package org.bhupendra.lld.parkingSystem;

abstract class ParkingSlot {
    private String id;
    private boolean isFree;
    Vehicle presentVehicle;
    private final SlotType slotType;

    public ParkingSlot(String id, SlotType slotType) {
        this.id = id;
        this.slotType = slotType;
        this.isFree = true;
    }

    public boolean isFree() {
        return isFree;
    }
    public SlotType getSlotType(){
        return slotType;
    }

    public Vehicle getPresentVehicle() {
        return presentVehicle;
    }

    public void freeUp(){
        isFree = true;
        presentVehicle=null;
    }
    public boolean parkVehicle(Vehicle vehicle){
        if(isFree){
           presentVehicle = vehicle;
           isFree=false;
           return true;
           // we could have returned the slot id otherwise null
        }
        return false;
    }
}

class CompactSlot extends ParkingSlot {

    public CompactSlot(String id, SlotType slotType) {
        super(id, slotType);
    }
}

class LargeSlot extends ParkingSlot {

    public LargeSlot(String id, SlotType slotType) {
        super(id, slotType);
    }
}

class MotorCycleSlot extends ParkingSlot {

    public MotorCycleSlot(String id, SlotType slotType) {
        super(id, slotType);
    }
}

class ElectricSlot extends ParkingSlot {

    public ElectricSlot(String id, SlotType slotType) {
        super(id, slotType);
    }
}

class HandicappedSlot extends ParkingSlot {

    public HandicappedSlot(String id, SlotType slotType) {
        super(id, slotType);
    }
}

enum SlotType{
    COMPACT,LARGE,MOTORCYCLE, HANDICAPPED,ELECTRIC
}

