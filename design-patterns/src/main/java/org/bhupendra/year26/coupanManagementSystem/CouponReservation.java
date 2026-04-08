package org.bhupendra.year26.coupanManagementSystem;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
public class CouponReservation {
    private final String reservationId;
    private final String couponId;
    private final String userId;
    private final String orderId;

    @Setter
    private ReservationStatus status;
    private final LocalDateTime expiryTime;

    public CouponReservation(String reservationId, String couponId, String userId, String orderId) {
        this.reservationId = reservationId;
        this.couponId = couponId;
        this.userId = userId;
        this.orderId = orderId;
        this.status = ReservationStatus.RESERVED;
        this.expiryTime = LocalDateTime.now().plusMinutes(10);
    }
}
