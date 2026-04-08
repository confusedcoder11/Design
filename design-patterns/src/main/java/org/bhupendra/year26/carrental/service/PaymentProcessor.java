package org.bhupendra.year26.carrental.service;

import org.bhupendra.year26.carrental.model.Booking;
import org.bhupendra.year26.carrental.strategy.PaymentStrategy;

public class PaymentProcessor {
    private final PaymentStrategy paymentStrategy;

    public PaymentProcessor(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public boolean processPayment(Booking booking) {
        return paymentStrategy.Pay(booking);
    }
}
