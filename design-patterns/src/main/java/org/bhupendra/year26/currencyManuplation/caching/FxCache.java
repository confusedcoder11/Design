package org.bhupendra.year26.currencyManuplation.caching;

import java.math.BigDecimal;

public interface FxCache {
    BigDecimal get(String key);
    void put(String key, BigDecimal rate, int ttlSeconds);
}
