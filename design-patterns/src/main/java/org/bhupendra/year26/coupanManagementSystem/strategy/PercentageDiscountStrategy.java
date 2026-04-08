package org.bhupendra.year26.coupanManagementSystem.strategy;

import org.bhupendra.year26.coupanManagementSystem.Cart;

public class PercentageDiscountStrategy implements DiscountStrategy {
    private double percentage;
    private double maxDiscount;

    public PercentageDiscountStrategy(double percentage, double maxDiscount) {
        this.percentage = percentage;
        this.maxDiscount = maxDiscount;
    }

    @Override
    public double calculateDiscount(Cart cart) {
        double discount = (cart.getValue() * percentage)/100.0;
        return Math.min(discount,maxDiscount);
    }
}
