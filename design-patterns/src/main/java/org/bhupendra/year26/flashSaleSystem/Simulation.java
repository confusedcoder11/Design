package org.bhupendra.year26.flashSaleSystem;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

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

 * */

/**
 If interviewer asks:
 ❓ Why not use synchronized?
    You say:
     synchronized would work but reduces throughput.
     AtomicInteger provides non-blocking concurrency using CAS.

 ❓ Is this 100% safe?
    You say:
     Yes for single-instance system.
     For distributed systems, we would need Redis or distributed locking.
 * */


public class Simulation {
    public static void main(String[] args) throws InterruptedException {
        int TOTAL_INVENTORY=30;
        int TOTAL_USERS = 50;

        FlashSale sale = new FlashSale("1",TOTAL_INVENTORY);
        FlashSaleService service = new FlashSaleService(sale);

        ExecutorService executor = Executors.newFixedThreadPool(50);

        for(int i=1;i<=TOTAL_USERS;i++){
            String userId = "user "+i;
            executor.submit(
                    ()-> service.tryPurchase(userId)
            );
        }

        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.SECONDS);

        System.out.println("\n===== FINAL RESULT =====");
        System.out.println("Initial Inventory : " + TOTAL_INVENTORY);
        System.out.println("Remaining Inventory: " + sale.getRemainingInventory());
        System.out.println("Total Orders Created: " + service.totalOrders());
        System.out.println("========================");
    }
}
