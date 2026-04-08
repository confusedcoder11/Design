package org.bhupendra.lld.elevatorSystem;

import lombok.Getter;

@Getter
public class Request {
    private int sourceFloor;
    private int destinationFloor;

    public Request(int sourceFloor, int destinationFloor) {
        this.sourceFloor = sourceFloor;
        this.destinationFloor = destinationFloor;
    }

    public Direction getDirection(){
        return destinationFloor > sourceFloor ? Direction.UP : Direction.DOWN;
    }
}
