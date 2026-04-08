package org.bhupendra.lld.parkingSystem;

import java.time.LocalDateTime;
import java.util.Date;

//Parking Ticket
public class Ticket {
    private static int ticketCounter = 0;

    private final LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private Vehicle vehicle;
    private Double amount;
    private String ticketId;

    public Ticket(Vehicle v, LocalDateTime startTime) {
        vehicle=v;
        entryTime=startTime;
        ticketId= "TICKET:"+(++ticketCounter);
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public void setExitTime(LocalDateTime exitTime) {
        this.exitTime = exitTime;
    }
    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }
    public Double getAmount() {
        return amount;
    }

    public String getTicketId() {
        return ticketId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void printTicket(){
        System.out.println("----- Ticket -----");
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Vehicle: " + vehicle.getLicenseNumber());
        System.out.println("Entry: " + entryTime);
        System.out.println("---------------------------");
    }

}
