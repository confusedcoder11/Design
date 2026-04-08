package org.bhupendra.year26.fromAI.adssystem.strategy;

import org.bhupendra.year26.fromAI.adssystem.model.Ad;
import org.bhupendra.year26.fromAI.adssystem.model.AdSlot;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class RandomAdStrategy implements AdSelectionStrategy {
    @Override
    public Ad selectAd(List<Ad> eligibleAds, AdSlot slot) {
        if (eligibleAds == null || eligibleAds.isEmpty()) return null;
        int index = ThreadLocalRandom.current().nextInt(eligibleAds.size());
        return eligibleAds.get(index);
    }
}
