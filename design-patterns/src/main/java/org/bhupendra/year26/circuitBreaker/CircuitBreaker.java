package org.bhupendra.year26.circuitBreaker;

import lombok.Getter;

public class CircuitBreaker {
    private final int failureThreshold;
    private final Long backOffMillis;

    private int failureCount;
    private Long lastFailureTime;

    private CircuitState state;

    private boolean trialRequestInProgress;
    public CircuitBreaker(int failureThreshold, Long backOffMillis) {
        this.failureThreshold = failureThreshold;
        this.backOffMillis = backOffMillis;
        this.state = CircuitState.CLOSED;
        this.failureCount = 0;
        this.lastFailureTime = 0L;
        this.trialRequestInProgress = false;
    }

    public synchronized CircuitState getState(){
        return state;
    }

    public synchronized void recordFailure(){
        failureCount++;
        lastFailureTime= System.currentTimeMillis();
        trialRequestInProgress = false;
        if(failureCount>=failureThreshold){
            state=CircuitState.OPEN;
        }
    }

    public synchronized void recordSuccess(){
        failureCount=0;
        trialRequestInProgress = false;
        state=CircuitState.CLOSED;
    }


    public synchronized boolean allowRequest(){
        if(state.equals(CircuitState.OPEN)){
            Long now = System.currentTimeMillis();
            if(now-lastFailureTime>=backOffMillis){
                state = CircuitState.HALF_OPEN;
                trialRequestInProgress = false;
                return true;
            }
            return false;
        }
        if(state.equals(CircuitState.HALF_OPEN)){
            if(trialRequestInProgress){ return false;}
            trialRequestInProgress = true;
        }
        return true;
    }
}
