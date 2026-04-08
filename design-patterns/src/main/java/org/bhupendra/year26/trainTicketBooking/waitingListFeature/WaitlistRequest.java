package org.bhupendra.year26.trainTicketBooking.waitingListFeature;

import lombok.Getter;

import java.util.UUID;

@Getter
public class WaitlistRequest {
    private final String requestId = UUID.randomUUID().toString();
    private final int seatCount;

    public WaitlistRequest(int seatCount) {
        this.seatCount = seatCount;
    }

    @Override
    public String toString() {
        return "WaitlistRequest{id=" + requestId +
                ", seats=" + seatCount + "}";
    }
}

