package org.bhupendra.year26.coupanManagementSystem;

import java.time.LocalDateTime;

public class CouponService {
    private final CouponRepo couponRepo;
    private final CouponReservationRepo couponReservationRepo;


    public CouponService(CouponRepo couponRepo, CouponReservationRepo couponReservationRepo) {
        this.couponRepo = couponRepo;
        this.couponReservationRepo = couponReservationRepo;
    }

    public boolean applyCoupon(String couponCode, Cart cart, String orderid) {
        boolean isValid = validateCoupon(couponCode, cart);
        if (!isValid) {
            System.out.println("Coupon is not valid for user " + cart.getUserId());
            return false;
        }

        // if coupon is valid try to reserve
        boolean reserved = couponRepo.tryReserveCoupon(couponCode);
        if (!reserved) {
            System.out.println("Coupon reservation failed for user " + cart.getUserId());
            return false;
        }
            // create coupon reservation
            CouponReservation reservation = new CouponReservation(
                    "RES-" + orderid + "-" + couponCode,
                    couponCode,
                    cart.getUserId(),
                    orderid
            );

            couponReservationRepo.save(reservation);
            System.out.println("Coupon applied successfully for user " + cart.getUserId());
            return true;

    }

    public void confirmCoupon(String orderId ){
        CouponReservation reservation = couponReservationRepo.get(orderId);
        if(reservation==null){
            System.out.println("Coupon reservation for user " + orderId + " not found");
            return;
        }
        if(reservation.getStatus()!= ReservationStatus.RESERVED){
            System.out.println("Coupon reservation for user " + orderId + " not in RESERVED state");
            return;
        }
        reservation.setStatus(ReservationStatus.REDEEMED);
        couponReservationRepo.save(reservation);
    }

    public void releaseCoupon(String orderId){
        CouponReservation reservation = couponReservationRepo.get(orderId);
        if(reservation==null){
            System.out.println("Coupon reservation for user " + orderId + " not found");
            return;
        }
        if(reservation.getStatus()!= ReservationStatus.RESERVED){
            System.out.println("Coupon reservation for user " + orderId + " not in RESERVED state");
            return;
        }
        couponRepo.releaseUsage(reservation.getCouponId());
        reservation.setStatus(ReservationStatus.REVERSED);
        couponReservationRepo.save(reservation);
    }




    private boolean validateCoupon(String couponCode, Cart cart) {
        Coupon coupon = getCoupon(couponCode);
        if(coupon == null){
            System.out.println("Coupon not found "+couponCode);
            return false;
        }
        // check validity window
        if(coupon.getValidFrom().isAfter(LocalDateTime.now())
                || coupon.getValidTo().isBefore(LocalDateTime.now())){
            System.out.println("Coupon code not applicable in this time window "+couponCode);
            return false;
        }
        // check min cart value
        if(cart.getValue()< coupon.getMinCartValue()) {
            return false;
        }
        // check restaurant applicability
        if(!coupon.getApplicableRestaurants().contains(cart.getRestaurantId())) {
            System.out.println("Coupon not applicable for this restaurant "+cart.getRestaurantId());
            return false;
        }
        return true;
    }

    public void saveCoupon(Coupon coupon){
        couponRepo.save(coupon);
    }

    public Coupon getCoupon(String id){
        return couponRepo.get(id);
    }

    public double calculateDiscount(String couponCode, Cart cart){
        Coupon coupon = getCoupon(couponCode);
        if(coupon ==null){
            return 0.0;
        }
        return coupon.getDiscountStrategy().calculateDiscount(cart);
    }
}
