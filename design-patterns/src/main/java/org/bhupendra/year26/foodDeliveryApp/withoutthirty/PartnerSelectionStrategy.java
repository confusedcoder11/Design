package org.bhupendra.year26.foodDeliveryApp.withoutthirty;

import java.util.List;

public interface PartnerSelectionStrategy {
    List<DeliveryPartner> selectTopPartners(List<DeliveryPartner> all, int limit);
}

