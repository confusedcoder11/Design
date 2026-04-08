package org.bhupendra.lld.parkingSystem;

import java.time.Duration;
import java.time.LocalDateTime;

public class BillingService {
    public static double calculateBillAmount(Ticket ticket,ChargeStrategy chargeStrategy) {
        LocalDateTime exitTime = ticket.getExitTime();
        LocalDateTime entryTime=ticket.getEntryTime();

        Double hours= (double) Duration.between(entryTime, exitTime).toHours();

        if(hours==0) {
            hours= 1.0;
        }

        return chargeStrategy.fareCalc(ticket.getVehicle(), hours);

    }
}
