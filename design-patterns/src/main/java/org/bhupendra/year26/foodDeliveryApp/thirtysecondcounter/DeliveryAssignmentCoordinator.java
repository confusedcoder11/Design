package org.bhupendra.year26.foodDeliveryApp.thirtysecondcounter;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicReference;

public class DeliveryAssignmentCoordinator {

    private final ExecutorService executor = Executors.newFixedThreadPool(5);
    private final ScheduledExecutorService scheduler =
            Executors.newSingleThreadScheduledExecutor();

    private final AtomicReference<String> assignedPartner =
            new AtomicReference<>(null);

    public Optional<String> assign(
            String orderId,
            List<DeliveryPartner> partners,
            PartnerAvailabilityTracker availabilityTracker
    ) throws InterruptedException {

        CountDownLatch latch = new CountDownLatch(partners.size());

        // 30-second timeout
        ScheduledFuture<?> timeoutTask = scheduler.schedule(() -> {
            if (assignedPartner.get() == null) {
                System.out.println("⏰ Timeout reached for order " + orderId);
            }
        }, 30, TimeUnit.SECONDS);

        for (DeliveryPartner partner : partners) {
            executor.submit(() -> {
                try {
                    if (!availabilityTracker.isAvailable(partner.getId())) {
                        latch.countDown();
                        return;
                    }

                    Thread.sleep(ThreadLocalRandom.current().nextInt(500, 2000));
                    PartnerResponse response = partner.respond();

                    if (response == PartnerResponse.ACCEPT) {
                        if (assignedPartner.compareAndSet(null, partner.getId())) {
                            System.out.println("✅ Partner ACCEPTED: " + partner.getId());
                            timeoutTask.cancel(true);
                        } else {
                            System.out.println("❌ Partner auto-cancelled: " + partner.getId());
                        }
                    } else {
                        System.out.println("❌ Partner " + response + ": " + partner.getId());
                        availabilityTracker.block(partner.getId());
                    }
                } catch (Exception ignored) {
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await(35, TimeUnit.SECONDS);
        return Optional.ofNullable(assignedPartner.get());
    }
}

