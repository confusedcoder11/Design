package org.bhupendra.year26.parkingLot;


import org.bhupendra.year26.parkingLot.model.*;
import org.bhupendra.year26.parkingLot.strategy.CardPayment;
import org.bhupendra.year26.parkingLot.strategy.PaymentStrategy;
import org.bhupendra.year26.parkingLot.strategy.PricingStrategy;
import org.bhupendra.year26.parkingLot.strategy.TimeBasedPricing;

import java.util.List;

public class Simulation {
    public static void main(String[] args){
        // will have singleton instance of ParkingLot class, entry point of client interaction
        ParkingLot parkingLot = ParkingLot.getInstance();
        PricingStrategy pricingStrategy = new TimeBasedPricing();
        PaymentStrategy paymentStrategy = new CardPayment();
        // Define entry and exit gates
        EntryGate entryGate = new EntryGate("EG1");
        ExitGate exitGate = new ExitGate("XG1");
        // add floors
        Floor f1 = new Floor("1");
        // each floor will have parkingSlot
        ParkingSlot s1 = new ParkingSlot("f1s1", VehicleType.CAR);
        ParkingSlot s2 = new ParkingSlot("f1s2", VehicleType.CAR);
        ParkingSlot s3 = new ParkingSlot("f1s3", VehicleType.BIKE);

        // add slots
        f1.addSlots(List.of(s1,s2,s3));
//        ParkingSlot s4 = new ParkingSlot("f1s4", VehicleType.BIKE);
//        f1.addSlot(s4);

        // addFloor to parkingLot
        parkingLot.addFloor(f1);

        // create vehicle
        Vehicle car = VehicleFactory.createVehicle("KA-23 AB 2345", VehicleType.CAR);
        Ticket parkingTicket = entryGate.parkVehicle(car,System.currentTimeMillis());

        // now collect vehicle
        Long exitTime = System.currentTimeMillis();
        exitGate.unParkVehicle(parkingTicket,exitTime,pricingStrategy,paymentStrategy);


        // try to simulate multiple vehicle at a time
        Vehicle bike1 = VehicleFactory.createVehicle("KA-23 XB 2321", VehicleType.BIKE);
        Vehicle bike2 = VehicleFactory.createVehicle("KA-23 BB 2325", VehicleType.BIKE);

        Thread t1 = new Thread(
                ()-> entryGate.parkVehicle(bike1,System.currentTimeMillis())
        );
        Thread t2 = new Thread(
                ()-> entryGate.parkVehicle(bike2,System.currentTimeMillis())
        );
        t1.start();
        t2.start();

        parkingLot.printStatus();


    }
}
