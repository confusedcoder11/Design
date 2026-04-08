package org.bhupendra.year26.coupanManagementSystem;

import lombok.Getter;
import org.bhupendra.year26.coupanManagementSystem.strategy.DiscountStrategy;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Getter
public class Coupon {
    private final String couponId;
    private final CouponType couponType;
    private final DiscountStrategy discountStrategy;
    private final double minCartValue;
    private final HashSet<String> applicableRestaurants; // null or empty means global


    private final LocalDateTime validFrom;
    private final LocalDateTime validTo;

    private final int totalUsesLimit;
    private final AtomicInteger usedCount = new AtomicInteger(0);


    public Coupon(String couponId, CouponType couponType, DiscountStrategy discountStrategy, double minCartValue,
                  List<String> applicableRestaurants, LocalDateTime validFrom, LocalDateTime validTo,
                  int totalUsesLimit) {
        this.couponId = couponId;
        this.couponType = couponType;
        this.discountStrategy = discountStrategy;
        this.minCartValue = minCartValue;
        this.applicableRestaurants = new HashSet<>(applicableRestaurants);
        this.validFrom = validFrom;
        this.validTo = validTo;
        this.totalUsesLimit = totalUsesLimit;
    }

    public double calculateDiscount(double value) {
        return 0;
    }
}
