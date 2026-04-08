package org.bhupendra.year26.carrental.strategy;

import org.bhupendra.year26.carrental.model.Booking;

public class CreditCardPaymentStrategy implements PaymentStrategy {
    @Override
    public boolean Pay(Booking booking) {
        System.out.println("Credit card payment of amount "+booking.getCharge());
        return true;
    }
}
