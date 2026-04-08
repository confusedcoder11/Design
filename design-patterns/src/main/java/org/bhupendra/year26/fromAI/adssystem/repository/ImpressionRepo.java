package org.bhupendra.year26.fromAI.adssystem.repository;

import org.bhupendra.year26.fromAI.adssystem.model.Impression;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ImpressionRepo {
    private final Map<String, Impression> impressions = new HashMap<>();
    private final Map<String, List<String>> adToImpressions = new HashMap<>();

    public void save(Impression impression) {
        impressions.put(impression.getId(), impression);
        adToImpressions
                .computeIfAbsent(impression.getAdId(), k -> new ArrayList<>())
                .add(impression.getId());
    }

    public List<Impression> getByAdId(String adId) {
        List<String> ids = adToImpressions.get(adId);
        if (ids == null) return new ArrayList<>();
        List<Impression> result = new ArrayList<>();
        for (String id : ids) {
            Impression i = impressions.get(id);
            if (i != null) result.add(i);
        }
        return result;
    }

    public long countByAdId(String adId) {
        return getByAdId(adId).size();
    }
}
