package org.bhupendra.lld.parkingSystem;

public class ParkingSlotFactory {
    public static ParkingSlot createParkingSlot(String id,SlotType slotType) {
        switch (slotType) {
            case HANDICAPPED : return new HandicappedSlot(id,slotType);
            case MOTORCYCLE: return new MotorCycleSlot(id,slotType);
            case ELECTRIC: return new ElectricSlot(id,slotType);
            case LARGE: return new LargeSlot(id,slotType);
            case COMPACT: return  new CompactSlot(id,slotType);
            default: throw new RuntimeException("Invalid slot type : " + slotType);
        }
    }
}
