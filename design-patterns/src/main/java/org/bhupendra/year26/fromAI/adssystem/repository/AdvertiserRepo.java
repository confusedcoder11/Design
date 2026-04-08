package org.bhupendra.year26.fromAI.adssystem.repository;

import org.bhupendra.year26.fromAI.adssystem.model.Advertiser;

import java.util.HashMap;
import java.util.Map;

public class AdvertiserRepo {
    private final Map<String, Advertiser> advertisers = new HashMap<>();

    public void save(Advertiser advertiser) {
        advertisers.put(advertiser.getId(), advertiser);
    }

    public Advertiser getById(String id) {
        return advertisers.get(id);
    }
}
