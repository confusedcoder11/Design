package org.bhupendra.year26.circuitBreakerWithQueue;


import lombok.Getter;

@Getter
public class DownstreamConfig {
    private final int failureThreshold;
    private final Long backOffMillis;
    private final int retryLimit;
    private final Long retryDelayMillis;

    public DownstreamConfig(int failureThreshold,Long backOffMillis,int retryLimit,Long retryDelayMillis){
        this.failureThreshold=failureThreshold;
        this.backOffMillis=backOffMillis;
        this.retryLimit=retryLimit;
        this.retryDelayMillis=retryDelayMillis;
    }
}
