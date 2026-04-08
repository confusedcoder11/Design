package org.bhupendra.lld.airlineManagementSystem;


import lombok.Getter;
import org.bhupendra.lld.airlineManagementSystem.booking.Booking;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Passenger {
    private String username;
    private String name;
    private String containDetails;
    private List<Booking> history;

    public Passenger(String username, String name, String containDetails) {
        this.username = username;
        this.name = name;
        this.containDetails = containDetails;
        history = new ArrayList<Booking>();
    }

    public void addToHistory(Booking booking) {
        history.add(booking);
    }
}
