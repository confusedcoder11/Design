package org.bhupendra.lld.airlineManagementSystem;

import lombok.Getter;
import org.bhupendra.lld.airlineManagementSystem.seat.Seat;

import java.util.List;


@Getter
public class AirCraft {
    private String number;
    private String model;
    private int totalSeats;

    public AirCraft(String number,String model, int totalSeats) {
        this.number = number;
        this.model = model;
        this.totalSeats = totalSeats;
    }
}
