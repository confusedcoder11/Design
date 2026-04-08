package org.bhupendra.year26.flashSaleSystem.timeconstraint;


import lombok.Getter;

import java.time.LocalDateTime;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

import static java.time.LocalDateTime.now;

/**
 1️⃣ Why AtomicInteger?
 Because:
     It provides lock-free thread-safe updates
     compareAndSet() ensures no race condition
     Prevents overselling
 You can say:
    I used CAS (Compare-And-Swap) to ensure atomic inventory decrement under high concurrency.

 2️⃣ Why ConcurrentHashMap.newKeySet()?
     Thread-safe user tracking
     Prevents duplicate purchase
     O(1) operations

 Why Is It Thread Safe?

     Because ConcurrentHashMap:
     Uses bucket-level locking
     Not one global lock
     Uses CAS + synchronized only at bucket level
     Highly concurrent

 | HashSet                             | ConcurrentHashMap.newKeySet |
 | ----------------------------------- | --------------------------- |
 | Not thread safe                     | Thread safe                 |
 | Backed by HashMap                   | Backed by ConcurrentHashMap |
 | No concurrency control              | Bucket-level locking + CAS  |
 | Can corrupt under concurrent writes | Safe

 Two atomic systems:
     User-level atomic counter
     Global inventory atomic counter
     Rollback ensures consistency
     Still single-instance safe
     Distributed version needs Redis
 * */



public class FlashSale {
    @Getter
    private final String saleId;
    private AtomicInteger inventory;
    @Getter
    private final int maxQtyAllowedPerUser;
    @Getter
    private final LocalDateTime startTime;
    @Getter
    private final LocalDateTime endTime;

    private ConcurrentHashMap<String, AtomicInteger> userPurchases;


    public FlashSale(String saleId, int inventory, int maxQtyAllowedPerUser, LocalDateTime startTime, LocalDateTime endTime) {
        this.saleId = saleId;
        this.inventory = new AtomicInteger(inventory);
        this.maxQtyAllowedPerUser = maxQtyAllowedPerUser;
        this.startTime = startTime;
        this.endTime = endTime;
        this.userPurchases= new ConcurrentHashMap<>();
    }


    public int getRemainingInventory() {
        return inventory.get();
    }

    public boolean purchase(String userId, int qty) {
        // check window
        LocalDateTime currentTime = now();
        if(startTime.isAfter(currentTime) || endTime.isBefore(currentTime)){
            System.out.println("⏰ Sale not active for " + userId);
            return false;
        }

        // check if user even allowed to purchase
        userPurchases.putIfAbsent(userId,new AtomicInteger(0));
        AtomicInteger userCount = userPurchases.get(userId);

        while(true){
            int currentQty = userCount.get();
            if(qty+currentQty>maxQtyAllowedPerUser){
                System.out.println("⚠️ User limit exceeded: " + userId);
                return false;
            }

            if(userCount.compareAndSet(currentQty,qty+currentQty)){
                break;
            }

        }

        // 3️⃣ Deduct inventory atomically
        while(true){
            int current = inventory.get();
            if(current-qty<=0){
                userCount.addAndGet(-qty);
                System.out.println("❌ Sold out for " + userId);
                return false;
            }

            if(inventory.compareAndSet(current,current-qty)){
                System.out.println("🎉 Success for " + userId);
                return true;
            }
        }

    }
}
