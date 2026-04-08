package org.bhupendra.year26.parkingLot.strategy;

import org.bhupendra.year26.parkingLot.model.Ticket;

public class TimeBasedPricing implements PricingStrategy{
    @Override
    public Double calculateFee(Ticket ticket) {
        long diff = (long) Math.ceil((double) (ticket.getExitTime() - ticket.getEntryTime())
                /(1000*60*60));

        double chargePerHour = ticket.getVehicle().getChargePerHour();

        return diff * chargePerHour;
    }
}
