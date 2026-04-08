package org.bhupendra.year26.coupanManagementSystem;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class CouponExpiryScheduler {
    private final CouponService couponService;
    private final CouponReservationRepo reservationRepository;
    private final ScheduledExecutorService scheduler =
            Executors.newSingleThreadScheduledExecutor();

     CouponExpiryScheduler(CouponService couponService,
                          CouponReservationRepo reservationRepository) {
        this.couponService = couponService;
        this.reservationRepository = reservationRepository;
    }


    public void start() {
        scheduler.scheduleAtFixedRate(
                this::cleanupExpiredReservations,
                0,
                30,
                TimeUnit.SECONDS
        );
    }

    private void cleanupExpiredReservations() {

        List<CouponReservation> expired =
                reservationRepository.findExpiredReservations();

        for (CouponReservation r : expired) {

            System.out.println("⏰ Expired reservation found: " + r.getOrderId());

            couponService.releaseCoupon(r.getOrderId());
        }
    }

}
