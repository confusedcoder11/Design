package org.bhupendra.year26.foodDeliveryApp.thirtysecondcounter;

import java.util.List;

public interface PartnerSelectionStrategy {
    List<DeliveryPartner> select(List<DeliveryPartner> partners, int limit);
}

