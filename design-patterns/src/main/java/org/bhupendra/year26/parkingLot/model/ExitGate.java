package org.bhupendra.year26.parkingLot.model;

import org.bhupendra.year26.parkingLot.ParkingLot;
import org.bhupendra.year26.parkingLot.strategy.PaymentStrategy;
import org.bhupendra.year26.parkingLot.strategy.PricingStrategy;

import static org.bhupendra.year26.parkingLot.model.GateType.EXIT;

public class ExitGate extends Gate {
    public ExitGate(String id) {
        super(id);
    }
    @Override
    public GateType getGateType() {
        return EXIT;
    }

    public void unParkVehicle(Ticket ticket, Long exitTime, PricingStrategy pricingStrategy, PaymentStrategy paymentStrategy) {
        ParkingLot.getInstance().unParkVehicle(ticket,exitTime,pricingStrategy,paymentStrategy);
    }
}
