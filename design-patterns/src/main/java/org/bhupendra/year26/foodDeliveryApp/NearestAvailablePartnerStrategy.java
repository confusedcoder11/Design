package org.bhupendra.year26.foodDeliveryApp;



import org.bhupendra.year26.foodDeliveryApp.models.DeliveryPartner;

import java.util.List;
import java.util.Optional;


public class NearestAvailablePartnerStrategy implements PartnerMatchingStrategy {
    private final List<DeliveryPartner> partners;

    public NearestAvailablePartnerStrategy(List<DeliveryPartner> partners) {
        this.partners = partners;
    }


    @Override
    public Optional<DeliveryPartner> findPartner() {
        for(DeliveryPartner partner: partners){
            if(partner.tryReserving()){
                return Optional.of(partner);
            }
        }
        return Optional.empty();
    }
}
