package org.bhupendra.year26.circuitBreakerWithQueue;

import org.bhupendra.year26.circuitBreakerWithQueue.Exception.DefaultErrorClassifier;
import org.bhupendra.year26.circuitBreakerWithQueue.Exception.ExceptionClassifier;

import java.util.concurrent.Callable;

public class RetryExecutor {

    private final ExceptionClassifier classifier = new DefaultErrorClassifier();

    /**
     🗣 Interview One-Liners (Memorize)

         “Retrying non-retryable errors amplifies failures.”
         “Only transient failures should influence circuit state.”
         “Error classification prevents false positives in CB.”
     * */
    public  <T> T executeWithRetry(
            Callable<T> call,
            int maxRetries,
            Long retryDelayMillis) throws Exception {
        int attempt=0;
        while(true){

            try{
                return call.call();
            } catch (Exception e) {
                // 🔑 NEW DECISION POINT
                if (!classifier.isRetryable(e)) {
                    throw e; // ❌ fail fast
                }

                attempt++;
                if(attempt>=maxRetries){
                    throw e;
                }
                Thread.sleep(attempt*retryDelayMillis);
            }
        }
    }
}
