package org.bhupendra.year26.bookMyShow.strategy;

import org.bhupendra.year26.bookMyShow.models.Booking;

public class UPIPayment implements PaymentStrategy{
    @Override
    public boolean pay(Booking booking) {
        System.out.println("UPI payment done of amount "+booking.getAmount()+" for booking "+booking.getId());
        return true;
    }
}
