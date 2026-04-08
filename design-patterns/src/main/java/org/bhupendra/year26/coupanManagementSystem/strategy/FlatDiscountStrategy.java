package org.bhupendra.year26.coupanManagementSystem.strategy;

import org.bhupendra.year26.coupanManagementSystem.Cart;

public class FlatDiscountStrategy implements DiscountStrategy {
    private double amount;

    public FlatDiscountStrategy(double amount) {
        this.amount = amount;
    }

    @Override
    public double calculateDiscount(Cart cart) {
        return Math.min(amount,cart.getValue());
    }
}
