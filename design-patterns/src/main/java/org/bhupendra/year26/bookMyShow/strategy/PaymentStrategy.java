package org.bhupendra.year26.bookMyShow.strategy;

import org.bhupendra.year26.bookMyShow.models.Booking;

public interface PaymentStrategy {
    boolean pay(Booking booking);
}
