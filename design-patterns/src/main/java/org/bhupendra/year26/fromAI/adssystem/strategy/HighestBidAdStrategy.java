package org.bhupendra.year26.fromAI.adssystem.strategy;

import org.bhupendra.year26.fromAI.adssystem.model.Ad;
import org.bhupendra.year26.fromAI.adssystem.model.AdSlot;

import java.util.Comparator;
import java.util.List;

public class HighestBidAdStrategy implements AdSelectionStrategy {
    private final java.util.function.Function<Ad, Double> bidProvider;

    public HighestBidAdStrategy(java.util.function.Function<Ad, Double> bidProvider) {
        this.bidProvider = bidProvider;
    }

    @Override
    public Ad selectAd(List<Ad> eligibleAds, AdSlot slot) {
        if (eligibleAds == null || eligibleAds.isEmpty()) return null;
        return eligibleAds.stream()
                .max(Comparator.comparingDouble(bidProvider::apply))
                .orElse(null);
    }
}
