package org.bhupendra.year26.parkingLot.strategy;

import org.bhupendra.year26.parkingLot.model.Ticket;

public class UpiPayment implements PaymentStrategy{
    @Override
    public boolean processPayment(Ticket ticket) {
        System.out.println("Paid ₹" + ticket.getAmount() + " for ticket " + ticket.getTicketNumber() + " via UPI.");
        return true;
    }
}
