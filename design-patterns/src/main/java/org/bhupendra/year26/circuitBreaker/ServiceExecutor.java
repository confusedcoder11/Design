package org.bhupendra.year26.circuitBreaker;

import java.util.concurrent.Callable;

public class ServiceExecutor {
    private final RetryExecutor retryExecutor = new RetryExecutor();
    private final CircuitBreakerManager cbManager;

    public ServiceExecutor(CircuitBreakerManager cbManager){
        this.cbManager=cbManager;
    }

    public <T> T executeRequest(String service, Callable<T> callable) throws Exception{
        CircuitBreaker breaker = cbManager.getBreaker(service);
        DownstreamConfig config = cbManager.getConfig(service);

        if(!breaker.allowRequest()){
            throw new RuntimeException("Circuit OPEN for service: " + service);
        }

        try{
            T result = retryExecutor.executeWithRetry(callable,config.getRetryLimit(),config.getRetryDelayMillis());
            breaker.recordSuccess();
            return result;
        }catch(Exception e){
            breaker.recordFailure();
            throw e;
        }
    }
}
