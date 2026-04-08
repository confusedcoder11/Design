package org.bhupendra.lld.airlineManagementSystem.payment;


import lombok.Getter;

@Getter
public class Payment {
    private String id;
    private String bookingId;
    private double amount;
    private String paymentMethod;
    private PaymentStatus status;

    public Payment(String id, String bookingId, double amount, String paymentMethod) {
        this.id = id;
        this.bookingId = bookingId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.status = PaymentStatus.PENDING;
    }

    public void processPayment() {
        this.status = PaymentStatus.COMPLETED;
    }

    public void refundPayment() {
        this.status = PaymentStatus.REFUNDED;
    }
}
