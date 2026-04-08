package org.bhupendra.lld.parkingSystem;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Address address=new Address("Sydeny","6th main","5");
        ParkingLot lot=ParkingLot.getInstance("John Parking Center",address);

        ParkingSlot parkingSlot1=ParkingSlotFactory.createParkingSlot("C1",SlotType.COMPACT);
        ParkingSlot parkingSlot2=ParkingSlotFactory.createParkingSlot("C2",SlotType.COMPACT);
        ParkingSlot parkingSlot3=ParkingSlotFactory.createParkingSlot("C3",SlotType.COMPACT);
        List<ParkingSlot> parkingSlots = new ArrayList<>(List.of(parkingSlot1, parkingSlot2, parkingSlot3));
        Level level=new Level("1",parkingSlots);
        lot.addLevel(level);


        Vehicle c= VehicleFactory.createVehicle("LA-02 XU 2345",VehicleType.CAR);

        Vehicle t= VehicleFactory.createVehicle("LA-12 XU 2145",VehicleType.TRUCK);

        Ticket ticket=lot.parkVehicle(c);
        System.out.println(ticket);


        ticket=lot.parkVehicle(t);
        System.out.println(ticket);

        Thread.sleep(3000);

        ticket=lot.unParkVehicle(c);
        System.out.println(ticket.toString());

        ticket=lot.unParkVehicle(t);
        System.out.println(ticket);



        // To test thread safety
//        ParkingSlot[] slots = new ParkingSlot[5];
//        for (int i = 0; i < 5; i++) {
//            slots[i] = ParkingSlotFactory.createParkingSlot("C" + (i + 1), SlotType.COMPACT);
//        }
//        Level level=new Level("2", List.of(slots));
//        lot.addLevel(level);
//
//
//        ExecutorService executor = Executors.newFixedThreadPool(10);
//
//        for (int i = 0; i < 10; i++) {
//            final int carId = i;
//            executor.submit(() -> {
//                String license = "KA-01-" + (1000 + carId);
//                Vehicle car = VehicleFactory.createVehicle(license,VehicleType.CAR);
//                Ticket ticket = lot.parkVehicle(car);
//                try {
//                    Thread.sleep(1000);
//                } catch (InterruptedException e) {
//                    throw new RuntimeException(e);
//                }
//                ticket=lot.unParkVehicle(car);
//            });
//        }
//
//        executor.shutdown();
    }
}
