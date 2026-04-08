package org.bhupendra.year26.uber.strategy.pricing;

import org.bhupendra.year26.uber.model.Location;

public interface PricingStrategy {
    public double calculateFare(Location src, Location dest);
}
