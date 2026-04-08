package org.bhupendra.lld.parkingSystem;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ParkingLot {
    private String name;
    private Address Address;
    private static ParkingLot instance;
    private List<Level> levels;
    private Map<String, Ticket> activeTickets;


    private ParkingLot(String name,Address address) {
        this.name = name;
        this.Address = address;
        levels = new ArrayList<>();
//        activeTickets = new HashMap<>();
//        Thread-Safe Entry/Exit Handling
        activeTickets=new ConcurrentHashMap<>();
    }

    // singleton pattern used
    public static ParkingLot getInstance(String name, Address address) {
        if(instance == null) {
            instance=new ParkingLot(name,address);
        }
        return instance;
    }

    public void addLevel(Level level) {
        levels.add(level);
    }

    public Ticket parkVehicle(Vehicle vehicle) {
        for (Level level : levels) {
            ParkingSlot slot=level.getAvailableSlot(vehicle.getVehicleType());
            if(slot != null) {
                synchronized (slot) {
                    if(slot.isFree()){
                        if(slot.parkVehicle(vehicle)) {
                            // before parking, create ticket and return it;
                            Ticket parkingTicket=new Ticket(vehicle, LocalDateTime.now());
                            activeTickets.put(vehicle.getLicenseNumber(), parkingTicket);
                            System.out.println("Vehicle parked. Ticket: " + parkingTicket.getTicketId());
                            return parkingTicket;
                        }
                    }
                }

            }
        }
        System.out.println("No parking spot available. For vehicle type "+vehicle.getVehicleType());
        return null;
    }

    public Ticket unParkVehicle(Vehicle vehicle) {
        Ticket parkingTicket=activeTickets.get(vehicle.getLicenseNumber());
        if(parkingTicket == null) {
            System.out.println("No Ticket found for this vehicle : " + vehicle.getLicenseNumber());
            return null;
        }

        // before unParking the vehicle update ticket and collect the amount
        LocalDateTime exitTime = LocalDateTime.now();
        parkingTicket.setExitTime(exitTime);
        Double invoicedAmount=BillingService.calculateBillAmount(parkingTicket,new BusyHourChargeStrategy());
        parkingTicket.setAmount(invoicedAmount);

        Payment payment=new Payment(parkingTicket,PaymentMode.CREDIT_CARD);
        payment.printReceipt();

        for (Level level : levels) {
            for(ParkingSlot slot:level.getParkingSlots()){
                if(!slot.isFree() && slot.getPresentVehicle().getLicenseNumber().equals(vehicle.getLicenseNumber())){
                    synchronized (slot) {
                        slot.freeUp();
                        activeTickets.remove(vehicle.getLicenseNumber());
                        return parkingTicket;
                    }
                }
            }
        }
        return null;
    }

}
