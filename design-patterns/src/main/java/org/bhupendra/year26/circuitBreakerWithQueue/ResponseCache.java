package org.bhupendra.year26.circuitBreakerWithQueue;


import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;


/**
 * 🗣 Interview One-Liners (🔥 MEMORIZE)
 * “Circuit breaker + cache enables graceful degradation.”
 * “This cache is for resilience, not performance.”
 * “We only serve cache when the circuit is OPEN.”
 * “Better stale data than no data.”
 * */
public class ResponseCache<T> {

    private final Map<String,CacheEntry<T>> cache = new ConcurrentHashMap<>();

    public void put(String key, T value, long ttlMillis){
        cache.put(key, new CacheEntry<>(value, ttlMillis));
    }

    public T get(String key){
        CacheEntry<T> entry = cache.get(key);
        if(entry == null || entry.isExpired()){
            cache.remove(key);
            return null;
        }
        return entry.value;
    }



    private static class CacheEntry<T>{
        final T value;
        final long expiryTime;

        CacheEntry(T value, long ttlInMs) {
            this.expiryTime = ttlInMs;
            this.value = value;
        }

        boolean isExpired() {
            return System.currentTimeMillis() > expiryTime;
        }
    }


}
