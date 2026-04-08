package org.bhupendra.lld.coffeeVendingMachine;

public class PaymentProcessor {
    public boolean validatePayment(Payment payment,Integer coffeePrice) {
        return payment.getAmount() >= coffeePrice;
    }

    public void processPayment(Payment payment) {
        System.out.printf("Processing %s payment of amount %d%n", payment.getPaymentType(), payment.getAmount());
    }
}
