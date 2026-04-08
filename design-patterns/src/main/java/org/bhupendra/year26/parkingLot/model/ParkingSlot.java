package org.bhupendra.year26.parkingLot.model;

import lombok.Getter;

import java.util.concurrent.atomic.AtomicBoolean;

@Getter
public class ParkingSlot {
    private final String slotId;
    private final VehicleType type;

    private AtomicBoolean isOccupied;

    public ParkingSlot(String slotId,VehicleType type){
        this.isOccupied=new AtomicBoolean(false);
        this.slotId=slotId;
        this.type=type;
    }

    public boolean tryOccupy(){
        return isOccupied.compareAndSet(false,true);
    }

    public void vacate() {
        isOccupied.getAndSet(false);
    }
}
