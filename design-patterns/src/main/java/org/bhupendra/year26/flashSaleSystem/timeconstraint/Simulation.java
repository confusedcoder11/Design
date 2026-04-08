package org.bhupendra.year26.flashSaleSystem.timeconstraint;

import java.time.LocalDateTime;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Simulation {
    public static void main(String[] args) throws InterruptedException {
        FlashSale sale = new FlashSale(
                "1",
                20,
                2,
                LocalDateTime.now().minusMinutes(1),
                LocalDateTime.now().plusMinutes(5)
        );

        FlashSaleService flashSaleService = new FlashSaleService(sale);

        ExecutorService executor = Executors.newFixedThreadPool(10);

        for (int i = 1; i <= 30; i++) {
            String userId = "user-" + (i % 5); // simulate repeat users
            executor.submit(() -> flashSaleService.tryPurchase(userId, 1));
        }

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("Remaining Inventory: " + sale.getRemainingInventory());
    }
}
