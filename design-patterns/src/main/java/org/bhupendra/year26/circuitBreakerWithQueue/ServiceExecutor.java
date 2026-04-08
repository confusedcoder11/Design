package org.bhupendra.year26.circuitBreakerWithQueue;

import java.util.Objects;
import java.util.concurrent.Callable;

/**
 * 🗣 Interview One-Liners (🔥 MEMORIZE)
     * “Circuit breaker + cache enables graceful degradation.”
     * “This cache is for resilience, not performance.”
     * “We only serve cache when the circuit is OPEN.”
     * “Better stale data than no data.”
 * */
public class ServiceExecutor {
    private final ResponseCache<Objects> responseCache = new ResponseCache();
    private final RetryExecutor retryExecutor = new RetryExecutor();
    private final CircuitBreakerManager cbManager;

    public ServiceExecutor(CircuitBreakerManager cbManager){
        this.cbManager=cbManager;
    }

    public <T> T executeRequest(String service, Callable<T> callable, String cacheKey, long cacheTtlMills) throws Exception{
        CircuitBreaker breaker = cbManager.getBreaker(service);
        DownstreamConfig config = cbManager.getConfig(service);
        // Circuit breaker open servce cache
        if(!breaker.allowRequest()){
            T cached  = (T) responseCache.get(cacheKey);
            if(cached != null){
                System.out.println("⚡ Serving cached response");
                return cached;
            }
            throw new RuntimeException("Circuit OPEN for service: " + service);
        }

        try{
            T result = retryExecutor.executeWithRetry(callable,config.getRetryLimit(),config.getRetryDelayMillis());
            breaker.recordSuccess();
            responseCache.put(cacheKey, (Objects) result,cacheTtlMills);
            return result;
        }catch(Exception e){
            breaker.recordFailure();
            throw e;
        }
    }
}
