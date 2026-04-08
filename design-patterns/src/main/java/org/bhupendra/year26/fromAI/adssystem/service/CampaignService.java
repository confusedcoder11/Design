package org.bhupendra.year26.fromAI.adssystem.service;

import org.bhupendra.year26.fromAI.adssystem.exception.AdvertiserNotFoundException;
import org.bhupendra.year26.fromAI.adssystem.exception.CampaignNotFoundException;
import org.bhupendra.year26.fromAI.adssystem.enums.CampaignStatus;
import org.bhupendra.year26.fromAI.adssystem.model.Campaign;
import org.bhupendra.year26.fromAI.adssystem.repository.AdvertiserRepo;
import org.bhupendra.year26.fromAI.adssystem.repository.CampaignRepo;

import java.util.List;

public class CampaignService {
    private final CampaignRepo campaignRepo;
    private final AdvertiserRepo advertiserRepo;

    public CampaignService(CampaignRepo campaignRepo, AdvertiserRepo advertiserRepo) {
        this.campaignRepo = campaignRepo;
        this.advertiserRepo = advertiserRepo;
    }

    public Campaign createCampaign(String id, String advertiserId, String name, double budget, double bidPerImpression) {
        if (advertiserRepo.getById(advertiserId) == null)
            throw new AdvertiserNotFoundException("Advertiser not found: " + advertiserId);
        Campaign campaign = new Campaign(id, advertiserId, name, budget, bidPerImpression);
        campaignRepo.save(campaign);
        return campaign;
    }

    public Campaign getById(String id) {
        Campaign c = campaignRepo.getById(id);
        if (c == null) throw new CampaignNotFoundException("Campaign not found: " + id);
        return c;
    }

    public List<Campaign> getCampaignsByAdvertiser(String advertiserId) {
        return campaignRepo.getByAdvertiserId(advertiserId);
    }

    public void pauseCampaign(String campaignId) {
        Campaign c = getById(campaignId);
        c.setStatus(CampaignStatus.PAUSED);
    }

    public void activateCampaign(String campaignId) {
        Campaign c = getById(campaignId);
        c.setStatus(CampaignStatus.ACTIVE);
    }
}
