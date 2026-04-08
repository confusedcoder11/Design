package org.bhupendra.year26.uber.service;

import org.bhupendra.year26.uber.model.Rider;

import org.bhupendra.year26.uber.repo.RiderRepo;

public class RiderService {
    private final RiderRepo riderRepo;

    public RiderService(RiderRepo riderRepo) {
        this.riderRepo = riderRepo;
    }

    public Rider getRiderById(String id) {
        Rider rider= riderRepo.getRider(id);
        if(rider == null) {
            throw new RuntimeException("Rider with id " + id + " not found");
        }
        return rider;
    }

    public void registerRider(Rider rider) {
        riderRepo.save(rider);
    }
}
