package org.bhupendra.year26.parkingLot.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.bhupendra.year26.parkingLot.PaymentStatus;

@Getter
@Builder
public class Ticket {
    private String ticketNumber;
    private final Vehicle vehicle;
    private String floorId;
    private String slotId;
    private final Long entryTime;
    @Setter
    private Long exitTime;
    @Setter
    private Double amount;
    @Setter
    private PaymentStatus paymentStatus;
}
