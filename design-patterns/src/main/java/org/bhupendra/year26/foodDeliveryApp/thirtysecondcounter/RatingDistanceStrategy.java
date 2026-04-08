package org.bhupendra.year26.foodDeliveryApp.thirtysecondcounter;

import java.util.Comparator;
import java.util.List;

public class RatingDistanceStrategy implements PartnerSelectionStrategy {

    @Override
    public List<DeliveryPartner> select(List<DeliveryPartner> partners, int limit) {
        return partners.stream()
                .sorted(Comparator.comparingDouble(DeliveryPartner::score).reversed())
                .limit(limit)
                .toList();
    }
}

