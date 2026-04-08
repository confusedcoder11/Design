package org.bhupendra.year26.foodDeliveryApp.thirtysecondcounter;

import java.util.Random;

public class DeliveryPartner {
    private final String id;
    private final double rating;
    private final int distance; // meters

    public DeliveryPartner(String id, double rating, int distance) {
        this.id = id;
        this.rating = rating;
        this.distance = distance;
    }

    public String getId() {
        return id;
    }

    public double score() {
        return rating * 10 - distance * 0.01;
    }

    // Simulate accept / reject / ignore
    public PartnerResponse respond() {
        int r = new Random().nextInt(3);
        if (r == 0) return PartnerResponse.ACCEPT;
        if (r == 1) return PartnerResponse.REJECT;
        return PartnerResponse.NO_RESPONSE;
    }
}

