package org.bhupendra.year26.parkingLot.companyReservation;

import lombok.Getter;

import java.util.UUID;

/**
 * A company's reservation of a single slot for a time interval.
 * Multiple companies can reserve different slots; same slot cannot have overlapping reservations.
 */
@Getter
public class SlotReservation {
    private final String id;
    private final String companyId;
    private final String slotId;
    private final TimeInterval interval;

    public SlotReservation(String companyId, String slotId, TimeInterval interval) {
        this.id = UUID.randomUUID().toString();
        this.companyId = companyId;
        this.slotId = slotId;
        this.interval = interval;
    }
}
