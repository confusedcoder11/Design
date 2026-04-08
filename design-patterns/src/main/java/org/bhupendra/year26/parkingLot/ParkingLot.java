package org.bhupendra.year26.parkingLot;

import org.bhupendra.year26.parkingLot.model.Floor;
import org.bhupendra.year26.parkingLot.model.ParkingSlot;
import org.bhupendra.year26.parkingLot.model.Ticket;
import org.bhupendra.year26.parkingLot.model.Vehicle;
import org.bhupendra.year26.parkingLot.strategy.PaymentStrategy;
import org.bhupendra.year26.parkingLot.strategy.PricingStrategy;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class ParkingLot{
    private static volatile ParkingLot instance;

    private final Map<String, Floor> parkingFloors;

    private final Map<String, Ticket> tickets;

    private ParkingLot(){
        this.parkingFloors = new HashMap<>();
        this.tickets = new HashMap<>();
    }

    public static ParkingLot getInstance(){
        if(instance==null){
            synchronized(ParkingLot.class){
                if(instance==null){
                    instance=new ParkingLot();
                }
            }
        }
        return instance;
    }


    public Ticket parkVehicle(Vehicle vehicle, Long entryTime){
        // check is there any available slot for this vehicle
        for(Floor floor : parkingFloors.values()){
            // now check is there any slot on this floor is available for reserve
                // check is this slot can be book is available for this vehicle
                ParkingSlot parkingSlot = floor.findAvailableSpot(vehicle.getType());

                if(parkingSlot!=null){
                    // create ticket
                    String ticketNumber= UUID.randomUUID().toString();
                    Ticket ticket = Ticket.builder()
                            .ticketNumber(ticketNumber)
                            .vehicle(vehicle)
                            .floorId(floor.getNumber())
                            .slotId(parkingSlot.getSlotId())
                            .entryTime(entryTime)
                            .paymentStatus(PaymentStatus.PENDING)
                            .build();
                    tickets.put(ticketNumber,ticket);
                    System.out.println("Vehicle parked. Ticket: " + ticketNumber);
                    return ticket;
                }

        }
        System.out.println("No Spot available for "+vehicle.getType());
        return null;
    }


    public void unParkVehicle(Ticket ticket, Long exitTime ,PricingStrategy pricingStrategy,
                              PaymentStrategy paymentStrategy){
        String ticketId = ticket.getTicketNumber();
        if(!tickets.containsKey(ticketId)){
            System.out.println("Invalid ticket, not found in system");
            // can throw not found custom exception
            return;
        }
        // update exitTime
        ticket.setExitTime(exitTime);

        // calculate charge amount
        Double fee = pricingStrategy.calculateFee(ticket);
        // put on ticket
        ticket.setAmount(fee);
        PaymentProcessor processor = new PaymentProcessor(paymentStrategy);
        // pay
        boolean paid = processor.pay(ticket);

        if(!paid){
            System.out.println("Vehicle cannot exit. Payment unsuccessful.");
            return;
        }

        // vacate the place

        parkingFloors.get(ticket.getFloorId())
                .getParkingSlots()
                .get(ticket.getSlotId())
                        .vacate();
        tickets.remove(ticketId);
        System.out.println("Vehicle exited. Fee charged: ₹" + fee);
    }


    public void addFloors(List<Floor> floors){
        for(Floor floor : floors){
            parkingFloors.put(floor.getNumber(),floor);
        }
    }

    public void addFloor(Floor floor){
        parkingFloors.put(floor.getNumber(),floor);
    }

    public void printStatus() {
        parkingFloors.forEach((floorId, floor) -> {
            System.out.println("Floor: " + floorId);
            floor.getParkingSlots().values().forEach(spot -> {
                System.out.println(" Spot " + spot.getSlotId() + " [" + spot.getType() + "] - " + (spot.getIsOccupied().get() ? "Occupied" : "Free"));
            });
        });
    }
}
