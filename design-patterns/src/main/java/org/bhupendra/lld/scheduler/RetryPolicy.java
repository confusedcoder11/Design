package org.bhupendra.lld.scheduler;


import lombok.Getter;

@Getter
public class RetryPolicy {
    private int maxRetries;
    private long backOffTime;

    public RetryPolicy(int maxRetries, long backOffTime) {
        this.maxRetries = maxRetries;
        this.backOffTime = backOffTime;
    }

    public boolean shouldRetry(int attempts) {
        return attempts < maxRetries;
    }

    public long getBackOffTime(int attempts) {
        return backOffTime * (1L<<attempts);
    }
}
