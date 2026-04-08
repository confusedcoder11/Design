package org.bhupendra.year26.bookMyShow.models;

import lombok.Getter;


import java.util.HashMap;
import java.util.Map;

@Getter
public class Screen {
    String id;
    Map<String,Seat> seats=new HashMap<>();

    public Screen(String id){
        this.id=id;
    }

    public void addSeat(Seat s){
        seats.put(s.getId(),s);
    }

    public Seat getSeatById(String id){
        return seats.get(id);
    }
}
