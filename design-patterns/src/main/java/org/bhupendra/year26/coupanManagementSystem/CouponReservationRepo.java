package org.bhupendra.year26.coupanManagementSystem;


import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class CouponReservationRepo {
    private final Map<String, CouponReservation> couponReservationMap =
            new ConcurrentHashMap<>();


    public void save(CouponReservation reservation) {
        couponReservationMap.put(reservation.getOrderId(), reservation);
    }

    public CouponReservation get(String orderId) {
        return couponReservationMap.get(orderId);
    }

    public List<CouponReservation> findExpiredReservations(){
        return couponReservationMap.values().stream()
                .filter(r -> r.getStatus() == ReservationStatus.RESERVED)
                .filter(r -> r.getExpiryTime().isBefore(LocalDateTime.now()))
                .toList();
    }


}
