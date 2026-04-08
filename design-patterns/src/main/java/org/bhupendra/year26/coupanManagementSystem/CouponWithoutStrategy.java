package org.bhupendra.year26.coupanManagementSystem;

import lombok.Getter;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Getter
public class CouponWithoutStrategy {
    private final String couponId;
    private final CouponType couponType;
    private final double value; // flat value or percentage
    private final double maxDiscount;
    private final double minCartValue;
    private final HashSet<String> applicableRestaurants; // null or empty means global


    private final LocalDateTime validFrom;
    private final LocalDateTime validTo;

    private final int totalUsesLimit;
    private final AtomicInteger usedCount = new AtomicInteger(0);


    public CouponWithoutStrategy(String couponId, CouponType couponType, double value, double maxDiscount, double minCartValue,
                                 List<String> applicableRestaurants, LocalDateTime validFrom, LocalDateTime validTo,
                                 int totalUsesLimit) {
        this.couponId = couponId;
        this.couponType = couponType;
        this.value = value;
        this.maxDiscount = maxDiscount;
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
