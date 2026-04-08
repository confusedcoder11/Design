package org.bhupendra.year26.uber.model;

import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

import static java.time.Instant.now;

@Getter
public class Fare {
    private String id;
    private Product product;
    private Double estimatedCharge;
    private Location src;
    private Location dst;
    private Instant createdAt;

    public Fare(Double estimatedCharge, Product product, Location src, Location dst) {
        this.id = UUID.randomUUID().toString();
        this.estimatedCharge = estimatedCharge;
        this.product = product;
        this.src = src;
        this.dst = dst;
        this.createdAt = now();
    }
}
