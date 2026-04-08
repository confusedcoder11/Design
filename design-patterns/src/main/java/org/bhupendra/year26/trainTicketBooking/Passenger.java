package org.bhupendra.year26.trainTicketBooking;

import lombok.Getter;

@Getter
public class Passenger {
    private final String name;
    private final int age;

    public Passenger(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

