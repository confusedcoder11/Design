package org.bhupendra.year26.parkingLot.strategy;

import org.bhupendra.year26.parkingLot.model.Ticket;

public class EventBasedPricing implements PricingStrategy{
    @Override
    public Double calculateFee(Ticket ticket) {
        return 0.0;
    }
}
