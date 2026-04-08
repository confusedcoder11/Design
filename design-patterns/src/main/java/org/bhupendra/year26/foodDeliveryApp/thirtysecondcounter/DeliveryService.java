package org.bhupendra.year26.foodDeliveryApp.thirtysecondcounter;

import java.util.List;
import java.util.Optional;

public class DeliveryService {

    private static final int MAX_RETRIES = 5;
    private static final int BATCH_SIZE = 5;

    private final PartnerSelectionStrategy strategy =
            new RatingDistanceStrategy();

    private final PartnerAvailabilityTracker availabilityTracker =
            new PartnerAvailabilityTracker();

    public void assignOrder(String orderId, List<DeliveryPartner> allPartners)
            throws InterruptedException {

        int attempt = 0;

        while (attempt < MAX_RETRIES) {
            attempt++;
            System.out.println("\n🔁 Attempt " + attempt);

            List<DeliveryPartner> batch =
                    strategy.select(allPartners, BATCH_SIZE);

            DeliveryAssignmentCoordinator coordinator =
                    new DeliveryAssignmentCoordinator();

            Optional<String> assigned =
                    coordinator.assign(orderId, batch, availabilityTracker);

            if (assigned.isPresent()) {
                System.out.println("🎉 FINAL ASSIGNED PARTNER: " + assigned.get());
                return;
            }
        }

        System.out.println("🚨 ESCALATION: No partner found after retries");
    }
}

