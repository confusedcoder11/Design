package org.bhupendra.year26.parkingLot.companyReservation;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

/**
 * A company's booking of one or more slots for a time interval.
 * For each slot, no overlapping reservation or confirmed booking is allowed.
 */
@Getter
public class SlotBooking {
    private final String id;
    private final String companyId;
    private final List<String> slotIds;
    private final TimeInterval interval;
    @Setter
    private BookingStatus status;

    public SlotBooking(String companyId, List<String> slotIds, TimeInterval interval) {
        this.id = UUID.randomUUID().toString();
        this.companyId = companyId;
        this.slotIds = slotIds;
        this.interval = interval;
        this.status = BookingStatus.CONFIRMED;
    }
}
