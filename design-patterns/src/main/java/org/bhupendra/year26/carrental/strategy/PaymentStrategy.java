package org.bhupendra.year26.carrental.strategy;

import org.bhupendra.year26.carrental.model.Booking;

public interface PaymentStrategy {
    boolean Pay(Booking booking);
}
