package org.bhupendra.year26.fromAI.adssystem.repository;

import org.bhupendra.year26.fromAI.adssystem.enums.AdStatus;
import org.bhupendra.year26.fromAI.adssystem.model.Ad;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AdRepo {
    private final Map<String, Ad> ads = new HashMap<>();
    private final Map<String, List<String>> campaignToAds = new HashMap<>();

    public void save(Ad ad) {
        ads.put(ad.getId(), ad);
        campaignToAds
                .computeIfAbsent(ad.getCampaignId(), k -> new ArrayList<>())
                .add(ad.getId());
    }

    public Ad getById(String id) {
        return ads.get(id);
    }

    public List<Ad> getByCampaignId(String campaignId) {
        List<String> ids = campaignToAds.get(campaignId);
        if (ids == null) return new ArrayList<>();
        List<Ad> result = new ArrayList<>();
        for (String id : ids) {
            Ad ad = ads.get(id);
            if (ad != null) result.add(ad);
        }
        return result;
    }

    public List<Ad> getActiveAdsByCampaignId(String campaignId) {
        List<Ad> all = getByCampaignId(campaignId);
        List<Ad> active = new ArrayList<>();
        for (Ad ad : all) {
            if (ad.getStatus() == AdStatus.ACTIVE) active.add(ad);
        }
        return active;
    }
}
