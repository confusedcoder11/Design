package org.bhupendra.year26.fromAI.adssystem.service;

import org.bhupendra.year26.fromAI.adssystem.enums.CampaignStatus;
import org.bhupendra.year26.fromAI.adssystem.model.Ad;
import org.bhupendra.year26.fromAI.adssystem.model.AdSlot;
import org.bhupendra.year26.fromAI.adssystem.model.Campaign;
import org.bhupendra.year26.fromAI.adssystem.model.Impression;
import org.bhupendra.year26.fromAI.adssystem.repository.AdRepo;
import org.bhupendra.year26.fromAI.adssystem.repository.AdSlotRepo;
import org.bhupendra.year26.fromAI.adssystem.repository.CampaignRepo;
import org.bhupendra.year26.fromAI.adssystem.repository.ImpressionRepo;
import org.bhupendra.year26.fromAI.adssystem.strategy.AdSelectionStrategy;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class AdServingService {
    private final AdRepo adRepo;
    private final CampaignRepo campaignRepo;
    private final AdSlotRepo adSlotRepo;
    private final ImpressionRepo impressionRepo;
    private final AdSelectionStrategy selectionStrategy;

    public AdServingService(AdRepo adRepo, CampaignRepo campaignRepo, AdSlotRepo adSlotRepo,
                            ImpressionRepo impressionRepo, AdSelectionStrategy selectionStrategy) {
        this.adRepo = adRepo;
        this.campaignRepo = campaignRepo;
        this.adSlotRepo = adSlotRepo;
        this.impressionRepo = impressionRepo;
        this.selectionStrategy = selectionStrategy;
    }

    /**
     * Request an ad to display in the given slot for the user/session.
     * Returns the selected ad and records impression. Deducts from campaign budget.
     */
    public Ad serveAd(String slotId, String userId) {
        AdSlot slot = adSlotRepo.getById(slotId);
        if (slot == null) return null;

        List<Ad> eligibleAds = getEligibleAds();
        Ad selected = selectionStrategy.selectAd(eligibleAds, slot);
        if (selected == null) return null;

        Campaign campaign = campaignRepo.getById(selected.getCampaignId());
        double cost = campaign.getBidPerImpression() / 1000.0;  // CPM -> per impression
        if (campaign.getSpent() + cost > campaign.getBudget()) {
            return null;  // budget exhausted
        }

        campaign.addSpent(cost);
        String impressionId = "imp-" + UUID.randomUUID().toString().substring(0, 8);
        impressionRepo.save(new Impression(impressionId, selected.getId(), slotId, userId, Instant.now()));
        return selected;
    }

    private List<Ad> getEligibleAds() {
        List<Ad> eligible = new ArrayList<>();
        List<Campaign> allCampaigns = campaignRepo.getAll();
        for (Campaign c : allCampaigns) {
            if (c.getStatus() != CampaignStatus.ACTIVE || !c.hasBudgetRemaining()) continue;
            eligible.addAll(adRepo.getActiveAdsByCampaignId(c.getId()));
        }
        return eligible;
    }

    public long getImpressionCount(String adId) {
        return impressionRepo.countByAdId(adId);
    }
}
