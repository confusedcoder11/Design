package org.bhupendra.year26.foodDeliveryApp;

import org.bhupendra.year26.foodDeliveryApp.models.DeliveryPartner;

import java.util.Optional;

public interface PartnerMatchingStrategy {
    Optional<DeliveryPartner> findPartner();
}
