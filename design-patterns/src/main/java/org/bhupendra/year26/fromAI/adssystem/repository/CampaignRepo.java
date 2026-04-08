package org.bhupendra.year26.fromAI.adssystem.repository;

import org.bhupendra.year26.fromAI.adssystem.model.Campaign;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CampaignRepo {
    private final Map<String, Campaign> campaigns = new HashMap<>();
    private final Map<String, List<String>> advertiserToCampaigns = new HashMap<>();

    public void save(Campaign campaign) {
        campaigns.put(campaign.getId(), campaign);
        advertiserToCampaigns
                .computeIfAbsent(campaign.getAdvertiserId(), k -> new ArrayList<>())
                .add(campaign.getId());
    }

    public Campaign getById(String id) {
        return campaigns.get(id);
    }

    public List<Campaign> getByAdvertiserId(String advertiserId) {
        List<String> ids = advertiserToCampaigns.get(advertiserId);
        if (ids == null) return new ArrayList<>();
        List<Campaign> result = new ArrayList<>();
        for (String id : ids) {
            Campaign c = campaigns.get(id);
            if (c != null) result.add(c);
        }
        return result;
    }

    public List<Campaign> getAll() {
        return new ArrayList<>(campaigns.values());
    }
}
