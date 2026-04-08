package org.bhupendra.year26.carrental.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Builder
public class Booking {
    private String bookingId;
    private User user;
    private Branch pickUp;
    private Branch dropOff;
    @Setter
    private Long period;
    private long start;
    private long end;
    @Setter
    private double charge;
    private Vehicle vehicle;
    @Setter
    private BookingStatus status;
}
