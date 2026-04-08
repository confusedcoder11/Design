package org.bhupendra.year26.trainTicketBooking;

import lombok.Getter;

import java.util.*;

@Getter
public class Train {
    private final String trainNumber;
    private final String source;
    private final String destination;
    private final List<Coach> coaches;

    public Train(String trainNumber, String source, String destination, List<Coach> coaches) {
        this.trainNumber = trainNumber;
        this.source = source;
        this.destination = destination;
        this.coaches = coaches;
    }

    public boolean matches(String src, String dest) {
        return source.equalsIgnoreCase(src) && destination.equalsIgnoreCase(dest);
    }
}

