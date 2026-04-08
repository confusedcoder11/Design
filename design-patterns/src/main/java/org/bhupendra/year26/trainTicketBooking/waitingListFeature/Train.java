package org.bhupendra.year26.trainTicketBooking.waitingListFeature;
import lombok.Getter;

import java.util.List;

@Getter
public class Train {
    private final String trainNumber;
    private final List<Coach> coaches;

    public Train(String trainNumber, List<Coach> coaches) {
        this.trainNumber = trainNumber;
        this.coaches = coaches;
    }
}

