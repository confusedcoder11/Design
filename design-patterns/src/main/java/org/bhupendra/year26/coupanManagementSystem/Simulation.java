package org.bhupendra.year26.coupanManagementSystem;


import org.bhupendra.year26.coupanManagementSystem.strategy.FlatDiscountStrategy;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Req :
 *      Flat & Percentage Coupon
 *      Restaurant specific or global
 *      Min cart value
 *      Validity window
 *      User limits
 *      Expiry date
 *
 */
public class Simulation {
    public static void main(String[] args) {
        System.out.println("Welcome to Coupon Management System Simulation");
        CouponRepo couponRepo = new CouponRepo();
        CouponReservationRepo couponReservationRepo = new CouponReservationRepo();

        CouponService couponService = new CouponService(couponRepo, couponReservationRepo);
        CouponExpiryScheduler cleaner = new CouponExpiryScheduler(couponService,couponReservationRepo);
        cleaner.start();

        Coupon coupon = new Coupon(
                "NEWUSER50",
                CouponType.FLAT,
                new FlatDiscountStrategy(50.0),
                200.0,
                List.of("RESTAURANT1"),
                LocalDateTime.now().minusDays(1),
                LocalDateTime.now().plusDays(1),
                1
                );

        couponService.saveCoupon(coupon);

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        Runnable r1 = () -> checkOutFlow(couponService,"user1");
        Runnable r2 = () -> checkOutFlow(couponService,"user2");

        executorService.submit(r1);
        executorService.submit(r2);

        executorService.shutdown();

    }

    public static void checkOutFlow(CouponService couponService, String userId){
        // first create the cart
        Cart cart = new Cart(userId,"RESTAURANT1",500.0);
        String orderId = "order-"+userId+(Math.random()%10);
        // then apply coupon on top of it

        boolean isApplied=couponService.applyCoupon("NEWUSER50",cart,orderId);

        if(!isApplied){
            System.out.println("Coupon not applicable");
            return;
        }

        System.out.println(userId + " ✅ Coupon reserved");

        // simulating payment success for user1 and not failure for user2

        if(userId.equals("user2")){
            couponService.confirmCoupon(orderId);
            System.out.println( userId + " ✅ Coupon usage confirmed after payment success");
        } else {
            couponService.releaseCoupon(orderId);
            System.out.println( userId + " ❌ Coupon released after payment failure");
        }

    }


}
