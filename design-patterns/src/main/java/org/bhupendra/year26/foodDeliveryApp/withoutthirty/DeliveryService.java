package org.bhupendra.year26.foodDeliveryApp.withoutthirty;

import java.util.List;
import java.util.Optional;

public class DeliveryService {

    private final PartnerSelectionStrategy strategy = new RatingDistanceStrategy();

    public void assignWithRetry(String orderId, List<DeliveryPartner> partners) throws InterruptedException {

        int attempts = 0;

        while (attempts < 3) {
            attempts++;
            System.out.println("\n🔁 Attempt " + attempts);

            DeliveryAssignmentCoordinator coordinator =
                    new DeliveryAssignmentCoordinator();

            Optional<String> partner =
                    coordinator.assignOrder(orderId, partners, strategy);

            if (partner.isPresent()) {
                System.out.println("🎉 Final Assigned Partner: " + partner.get());
                return;
            }
        }

        System.out.println("🚨 No partner found after retries");
    }
}

