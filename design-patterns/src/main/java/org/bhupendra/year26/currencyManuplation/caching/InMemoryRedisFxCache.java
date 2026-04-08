package org.bhupendra.year26.currencyManuplation.caching;

import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

class InMemoryRedisFxCache implements FxCache {

    private static class CacheEntry {
        BigDecimal rate;
        long expiryTime;

        CacheEntry(BigDecimal rate, long expiryTime) {
            this.rate = rate;
            this.expiryTime = expiryTime;
        }
    }

    private final Map<String, CacheEntry> store = new ConcurrentHashMap<>();

    @Override
    public BigDecimal get(String key) {
        CacheEntry entry = store.get(key);

        if (entry == null) {
            System.out.println("Redis MISS for " + key);
            return null;
        }

        if (System.currentTimeMillis() > entry.expiryTime) {
            store.remove(key);
            System.out.println("Redis EXPIRED for " + key);
            return null;
        }

        System.out.println("Redis HIT for " + key);
        return entry.rate;
    }

    @Override
    public void put(String key, BigDecimal rate, int ttlSeconds) {
        long expiry = System.currentTimeMillis() + ttlSeconds * 1000L;
        store.put(key, new CacheEntry(rate, expiry));
        System.out.println("Stored in Redis: " + key + " = " + rate);
    }
}

