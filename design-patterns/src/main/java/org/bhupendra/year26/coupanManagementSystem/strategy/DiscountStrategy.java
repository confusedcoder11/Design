package org.bhupendra.year26.coupanManagementSystem.strategy;

import org.bhupendra.year26.coupanManagementSystem.Cart;

public interface DiscountStrategy {
    double calculateDiscount(Cart cart);
}
