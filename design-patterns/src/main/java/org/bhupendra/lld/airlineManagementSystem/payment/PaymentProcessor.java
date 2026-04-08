package org.bhupendra.lld.airlineManagementSystem.payment;

public class PaymentProcessor {

    private static PaymentProcessor instance;

    private PaymentProcessor() {
    }

    public static synchronized PaymentProcessor getInstance() {
        if (instance == null) {
            instance = new PaymentProcessor();
        }
        return instance;
    }

    public void processPayment(Payment payment) {
        // Logic to process payment
        payment.processPayment();
        System.out.println("Processing payment of amount: " + payment.getAmount());
    }

    public void refundPayment(Payment payment) {
        // Logic to refund payment
        payment.refundPayment();
        System.out.println("Refunding payment of amount: " + payment.getAmount());
    }
    public boolean validatePayment(Payment payment,double flightCost) {
        return payment.getAmount() >= flightCost;
    }
}
