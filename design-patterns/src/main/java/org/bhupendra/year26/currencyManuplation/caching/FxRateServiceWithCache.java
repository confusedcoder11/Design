package org.bhupendra.year26.currencyManuplation.caching;

import java.math.BigDecimal;

/**
 * The FX service first checks Redis using a currency-pair key. If the rate exists and hasn’t expired, it’s reused.
 * On a cache miss, the service fetches from the external provider, stores the rate with a TTL, and returns it.
 * Each transfer locks the retrieved rate, ensuring consistency even if the cache updates later.
 * */
public class FxRateServiceWithCache {

    private final FxCache cache;
    private static final int TTL_SECONDS = 60;

    FxRateServiceWithCache(FxCache cache) {
        this.cache = cache;
    }

    BigDecimal getLockedRate(String from, String to) {
        String key = "FX:" + from + ":" + to;

        BigDecimal rate = cache.get(key);
        if (rate != null) {
            return rate;
        }

        // Simulated HTTP call
        rate = fetchFromExternalProvider(from, to);

        cache.put(key, rate, TTL_SECONDS);
        return rate;
    }

    private BigDecimal fetchFromExternalProvider(String from, String to) {
        System.out.println("Calling external FX provider...");
        if (from.equals("USD") && to.equals("INR")) {
            return new BigDecimal("83.00");
        }
        throw new RuntimeException("FX not supported");
    }
}

