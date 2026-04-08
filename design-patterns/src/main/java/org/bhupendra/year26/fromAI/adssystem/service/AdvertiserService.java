package org.bhupendra.year26.fromAI.adssystem.service;

import org.bhupendra.year26.fromAI.adssystem.exception.AdvertiserNotFoundException;
import org.bhupendra.year26.fromAI.adssystem.model.Advertiser;
import org.bhupendra.year26.fromAI.adssystem.repository.AdvertiserRepo;

public class AdvertiserService {
    private final AdvertiserRepo advertiserRepo;

    public AdvertiserService(AdvertiserRepo advertiserRepo) {
        this.advertiserRepo = advertiserRepo;
    }

    public Advertiser register(String id, String name) {
        Advertiser advertiser = new Advertiser(id, name);
        advertiserRepo.save(advertiser);
        return advertiser;
    }

    public Advertiser getById(String id) {
        Advertiser a = advertiserRepo.getById(id);
        if (a == null) throw new AdvertiserNotFoundException("Advertiser not found: " + id);
        return a;
    }
}
