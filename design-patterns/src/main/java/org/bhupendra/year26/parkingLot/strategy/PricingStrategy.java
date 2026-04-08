package org.bhupendra.year26.parkingLot.strategy;

import org.bhupendra.year26.parkingLot.model.Ticket;

public interface PricingStrategy {
    Double calculateFee(Ticket ticket);
}
