package org.bhupendra.year26.foodDeliveryApp.withoutthirty;


import java.util.List;
import java.util.Optional;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicReference;

public class DeliveryAssignmentCoordinator {

    private final ExecutorService executor = Executors.newFixedThreadPool(5);
    private final AtomicReference<String> assignedPartner = new AtomicReference<>(null);

    public Optional<String> assignOrder(
            String orderId,
            List<DeliveryPartner> partners,
            PartnerSelectionStrategy strategy
    ) throws InterruptedException {

        List<DeliveryPartner> topPartners = strategy.selectTopPartners(partners, 5);
        CountDownLatch latch = new CountDownLatch(topPartners.size());

        for (DeliveryPartner partner : topPartners) {
            executor.submit(() -> {
                try {
                    Thread.sleep(ThreadLocalRandom.current().nextInt(500, 1500));

                    if (partner.respondToOffer()) {
                        if (assignedPartner.compareAndSet(null, partner.getId())) {
                            System.out.println("✅ Partner ACCEPTED: " + partner.getId());
                        } else {
                            System.out.println("❌ Partner " + partner.getId() + " auto-cancelled");
                        }
                    } else {
                        System.out.println("❌ Partner REJECTED: " + partner.getId());
                    }
                } catch (Exception ignored) {
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await(2, TimeUnit.SECONDS);
        return Optional.ofNullable(assignedPartner.get());
    }
}

