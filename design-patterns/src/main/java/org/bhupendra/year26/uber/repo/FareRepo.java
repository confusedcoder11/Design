package org.bhupendra.year26.uber.repo;

import org.bhupendra.year26.uber.model.Fare;

import java.time.Duration;
import java.time.Instant;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class FareRepo {

    private static class FareEntry{
        String riderId;
        Fare fare;
        Instant expirationTime;

        FareEntry(String riderId, Fare fare, Instant expirationTime) {
            this.riderId = riderId;
            this.fare = fare;
            this.expirationTime = expirationTime;
        }
    }

    private final ConcurrentHashMap<String, FareEntry> fareCache = new ConcurrentHashMap<>();
    private final ScheduledExecutorService cleaner = Executors.newSingleThreadScheduledExecutor();

    public FareRepo() {
        cleaner.scheduleAtFixedRate(
                this::evictExpiredFare,
                1,
                1,
                TimeUnit.MINUTES
        );
    }

    private void evictExpiredFare() {
        // iterate through it & evict where fare is expired

        Instant now = Instant.now();
//        fareCache.values().forEach(entry -> {
//            if (entry.expirationTime.isBefore(now)) {
//                fareCache.remove(entry.fare.getId());
//            }
//        });

        fareCache.entrySet().removeIf(
                entry ->
                        entry.getValue().expirationTime.isBefore(now));
    }

    public void save(Fare fare, String riderId, Duration ttl) {
        Instant expiryTime = Instant.now().plus(ttl);
        String fareId = fare.getId();
        fareCache.put(fareId, new FareEntry(riderId, fare, expiryTime));
    }

    public Fare getFare(String riderId, String fareId){
        FareEntry fareEntry = fareCache.get(fareId);

        if(fareEntry == null || fareEntry.expirationTime.isBefore(Instant.now())
        || !Objects.equals(fareEntry.riderId, riderId)){
            System.out.println("No fare found for " + riderId + " and " + fareId);
            return null;
        }

        return fareEntry.fare;
    }

}
