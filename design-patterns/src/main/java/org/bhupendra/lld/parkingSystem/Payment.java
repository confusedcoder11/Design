package org.bhupendra.lld.parkingSystem;


import java.time.LocalDateTime;

// Billing Logic & Payment Details
public class Payment {
    private final Ticket ticket;
    private final PaymentMode paymentMode;
    private final LocalDateTime paymentTime;

    public Payment(Ticket t, PaymentMode mode) {
        ticket=t;
        paymentMode=mode;
        paymentTime=LocalDateTime.now();
    }

    public void printReceipt() {
        System.out.println("----- PAYMENT RECEIPT -----");
        System.out.println("Ticket ID: " + ticket.getTicketId());
        System.out.println("Vehicle: " + ticket.getVehicle().getLicenseNumber());
        System.out.println("Entry: " + ticket.getEntryTime());
        System.out.println("Exit: " + ticket.getExitTime());
        System.out.println("Amount Paid: $" + ticket.getAmount());
        System.out.println("Payment Mode: " + paymentMode.name());
        System.out.println("Time: " + paymentTime);
        System.out.println("---------------------------");
    }
}

enum PaymentMode{
    CASH,CREDIT_CARD,DEBIT_CARD,WALLET
}
