package org.bhupendra.year26.flashSaleSystem;


import lombok.Getter;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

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
 | Can corrupt under concurrent writes | Safe                        |

 * */


public class FlashSale {
    @Getter
    private final String saleId;
    private AtomicInteger inventory;
    private Set<String> purchasedUsers;


    public FlashSale(String saleId,int inventory) {
        this.saleId = saleId;
        this.inventory = new AtomicInteger(inventory);
        this.purchasedUsers= ConcurrentHashMap.newKeySet();
    }


    public int getRemainingInventory() {
        return inventory.get();
    }

    public boolean purchase(String userId) {
        // first add user to track duplicate
        if(!purchasedUsers.add(userId)){
            System.out.println("⚠️ Duplicate purchase attempt by " + userId);
            return false;
        }

        while(true){
            int current = inventory.get();
            if(current<=0){
                purchasedUsers.remove(userId);
                System.out.println("❌ Sold out for " + userId);
                return false;
            }
            if(inventory.compareAndSet(current,current-1)){
                System.out.println("🎉 Success for " + userId);
                return true;
            }
        }

    }
}
