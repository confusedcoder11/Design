package org.bhupendra.year26.parkingLot;

import org.bhupendra.year26.parkingLot.model.Ticket;
import org.bhupendra.year26.parkingLot.strategy.PaymentStrategy;

public class PaymentProcessor {
    private final PaymentStrategy strategy;

    public PaymentProcessor(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public boolean pay(Ticket ticket) {
        boolean success = strategy.processPayment(ticket);
        if (success) {
            ticket.setPaymentStatus(PaymentStatus.CONFIRMED);
        } else {
            ticket.setPaymentStatus(PaymentStatus.FAILED);
            System.out.println("Payment failed for ticket: " + ticket.getTicketNumber());
        }
        return success;
    }
}
