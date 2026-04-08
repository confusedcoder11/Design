package org.bhupendra.year26.circuitBreaker;

import java.util.concurrent.Callable;

public class RetryExecutor {

    public  <T> T executeWithRetry(
            Callable<T> call,
            int maxRetries,
            Long retryDelayMillis) throws Exception {
        int attempt=0;
        while(true){
            try{
                return call.call();
            } catch (Exception e) {
                attempt++;
                if(attempt>=maxRetries){
                    throw e;
                }
                Thread.sleep(attempt*retryDelayMillis);
            }
        }
    }
}
