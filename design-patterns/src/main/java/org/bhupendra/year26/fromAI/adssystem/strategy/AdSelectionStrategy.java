package org.bhupendra.year26.fromAI.adssystem.strategy;

import org.bhupendra.year26.fromAI.adssystem.model.Ad;
import org.bhupendra.year26.fromAI.adssystem.model.AdSlot;

import java.util.List;

public interface AdSelectionStrategy {
    /**
     * Select one ad from eligible ads for the given slot.
     * @return selected ad or null if none eligible
     */
    Ad selectAd(List<Ad> eligibleAds, AdSlot slot);
}
