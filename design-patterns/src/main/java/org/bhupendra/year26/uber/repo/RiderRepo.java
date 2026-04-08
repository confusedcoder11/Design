package org.bhupendra.year26.uber.repo;

import org.bhupendra.year26.uber.model.Rider;

import java.util.HashMap;
import java.util.Map;

public class RiderRepo {
    private final Map<String, Rider> riders = new HashMap<>();

    public Rider getRider(String id) {
        return riders.get(id);
    }

    public void save(Rider rider) {
        riders.put(rider.getId(), rider);
    }
}
