package org.bhupendra.year26.fromAI.adssystem.service;

import org.bhupendra.year26.fromAI.adssystem.enums.AdType;
import org.bhupendra.year26.fromAI.adssystem.exception.AdNotFoundException;
import org.bhupendra.year26.fromAI.adssystem.exception.CampaignNotFoundException;
import org.bhupendra.year26.fromAI.adssystem.model.Ad;
import org.bhupendra.year26.fromAI.adssystem.repository.AdRepo;
import org.bhupendra.year26.fromAI.adssystem.repository.CampaignRepo;

import java.util.List;

public class AdService {
    private final AdRepo adRepo;
    private final CampaignRepo campaignRepo;

    public AdService(AdRepo adRepo, CampaignRepo campaignRepo) {
        this.adRepo = adRepo;
        this.campaignRepo = campaignRepo;
    }

    public Ad createAd(String id, String campaignId, String creativeContent, AdType adType) {
        if (campaignRepo.getById(campaignId) == null)
            throw new CampaignNotFoundException("Campaign not found: " + campaignId);
        Ad ad = new Ad(id, campaignId, creativeContent, adType);
        adRepo.save(ad);
        return ad;
    }

    public Ad getById(String id) {
        Ad ad = adRepo.getById(id);
        if (ad == null) throw new AdNotFoundException("Ad not found: " + id);
        return ad;
    }

    public List<Ad> getAdsByCampaign(String campaignId) {
        return adRepo.getByCampaignId(campaignId);
    }

    public void pauseAd(String adId) {
        Ad ad = getById(adId);
        ad.setStatus(org.bhupendra.year26.fromAI.adssystem.enums.AdStatus.PAUSED);
    }

    public void activateAd(String adId) {
        Ad ad = getById(adId);
        ad.setStatus(org.bhupendra.year26.fromAI.adssystem.enums.AdStatus.ACTIVE);
    }
}
