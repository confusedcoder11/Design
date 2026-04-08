package org.bhupendra.year26.foodDeliveryApp;


import org.bhupendra.year26.foodDeliveryApp.models.DeliveryPartner;

import java.util.Optional;

public class DeliveryPartnerAssignmentService {
    private final PartnerMatchingStrategy matchingStrategy;

    public DeliveryPartnerAssignmentService(PartnerMatchingStrategy matchingStrategy) {
        this.matchingStrategy = matchingStrategy;
    }

    public DeliveryPartner assignDriver(String orderId){
        Optional<DeliveryPartner> partner = matchingStrategy.findPartner();
        if(partner.isPresent()){
            System.out.println("Assigned partner "+ partner.get().getName() +
                    " for order " + orderId);
            return partner.get();
        }
        return null;
    }
}
