package org.bhupendra.year26.bookMyShow.models;

import lombok.Getter;

public abstract class Seat {
    @Getter
    String id;
    @Getter
    double price;

    public Seat(String id,double price){
        this.id=id;
        this.price=price;
    }

    public abstract SeatType getType();


}
