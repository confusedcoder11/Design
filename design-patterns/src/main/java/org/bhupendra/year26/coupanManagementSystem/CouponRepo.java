package org.bhupendra.year26.coupanManagementSystem;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class CouponRepo {
    private final Map<String, Coupon> couponMap;
    public CouponRepo() {
        couponMap = new ConcurrentHashMap<>();
    }

    public void save(Coupon coupon) {
        couponMap.put(coupon.getCouponId(), coupon);
    }

    public Coupon get(String id) {
        return couponMap.get(id);
    }

    public boolean tryReserveCoupon(String couponCode) {
        Coupon coupon = couponMap.get(couponCode);
        while(true){
            int usedCount = coupon.getUsedCount().get();
            if(usedCount>= coupon.getTotalUsesLimit()){
                return false;
            }
            if(coupon.getUsedCount().compareAndSet(usedCount, usedCount+1)) {
                return true;
            }
        }
    }

    public boolean releaseUsage(String couponCode){
        Coupon coupon = couponMap.get(couponCode);
        coupon.getUsedCount().decrementAndGet();
        return true;
    }
}
