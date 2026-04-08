package org.bhupendra.year26.circuitBreakerWithQueue.Exception;

import java.util.concurrent.TimeoutException;

public class DefaultErrorClassifier implements ExceptionClassifier {
    @Override
    public boolean isRetryable(Exception e) {
        if(e instanceof TimeoutException) return true;
        if(e instanceof HttpException){
            int statusCode = ((HttpException)e).getStatusCode();
            if(statusCode >=500 ){
                return true;
            }
        }
        return false;
    }
}
