package org.bhupendra.year26.foodDeliveryApp.withoutthirty;

import java.util.List;

public class FoodDeliverySimulation {

    public static void main(String[] args) throws InterruptedException {

        List<DeliveryPartner> partners = List.of(
                new DeliveryPartner("DP1", 4.9, 500),
                new DeliveryPartner("DP2", 4.7, 300),
                new DeliveryPartner("DP3", 4.8, 700),
                new DeliveryPartner("DP4", 4.6, 200),
                new DeliveryPartner("DP5", 4.5, 100),
                new DeliveryPartner("DP6", 4.3, 50)
        );

        DeliveryService service = new DeliveryService();
        service.assignWithRetry("ORDER123", partners);
    }
}
