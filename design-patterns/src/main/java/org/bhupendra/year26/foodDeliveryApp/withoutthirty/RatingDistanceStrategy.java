package org.bhupendra.year26.foodDeliveryApp.withoutthirty;

import java.util.Comparator;
import java.util.List;

public class RatingDistanceStrategy implements PartnerSelectionStrategy {

    @Override
    public List<DeliveryPartner> selectTopPartners(List<DeliveryPartner> all, int limit) {
        return all.stream()
                .sorted(Comparator.comparingDouble(DeliveryPartner::score).reversed())
                .limit(limit)
                .toList();
    }
}

