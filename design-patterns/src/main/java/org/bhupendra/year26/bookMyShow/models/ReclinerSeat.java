package org.bhupendra.year26.bookMyShow.models;

public class ReclinerSeat extends Seat{
    public ReclinerSeat(String id, double price){
        super(id,price);
    }
    @Override
    public SeatType getType() {
        return SeatType.RECLINER;
    }
}
