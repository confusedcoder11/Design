package org.bhupendra.year26.foodDeliveryApp.thirtysecondcounter;

import java.util.List;

public class FoodDeliveryTimerSimulation {

    public static void main(String[] args) throws InterruptedException {

        List<DeliveryPartner> partners = List.of(
                new DeliveryPartner("DP1", 4.9, 500),
                new DeliveryPartner("DP2", 4.8, 300),
                new DeliveryPartner("DP3", 4.7, 200),
                new DeliveryPartner("DP4", 4.6, 400),
                new DeliveryPartner("DP5", 4.5, 100),
                new DeliveryPartner("DP6", 4.4, 50)
        );

        DeliveryService deliveryService = new DeliveryService();
        deliveryService.assignOrder("ORDER-777", partners);
    }
}

