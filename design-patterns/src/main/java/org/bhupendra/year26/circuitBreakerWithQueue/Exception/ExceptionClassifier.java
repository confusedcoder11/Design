package org.bhupendra.year26.circuitBreakerWithQueue.Exception;

public interface ExceptionClassifier {
    boolean isRetryable(Exception e);
}
