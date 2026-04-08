package org.bhupendra.year26.foodDeliveryApp.withoutthirty;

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
        // Higher rating + closer distance = better
        return rating * 10 - distance * 0.01;
    }

    // Simulate accept / reject
    public boolean respondToOffer() {
        return new Random().nextBoolean(); // accept or reject
    }
}

