package org.bhupendra.year26.circuitBreakerWithQueue;

public class CircuitBreaker {
    private final int failureThreshold;
    private final Long backOffMillis;

    private Long lastFailureTime;

    private CircuitState state;

    private SlidingWindow window;

    /**
     * 🧩 Concept
         * Think of HALF_OPEN like this:
         * “Let exactly ONE request test the downstream.”
     * Everyone else:
         * ❌ blocked
         * ❌ no retries
         * ❌ no stampede
     * */
    private boolean trialRequestInProgress = false;

    public CircuitBreaker(int failureThreshold, Long backOffMillis,long windowMillis) {
        this.failureThreshold = failureThreshold;
        this.backOffMillis = backOffMillis;
        this.state = CircuitState.CLOSED;
        this.lastFailureTime = 0L;
        this.window = new SlidingWindow(windowMillis);
    }

    public synchronized CircuitState getState(){
        return state;
    }

    public synchronized void recordFailure(){
        window.recordFailure();
        lastFailureTime= System.currentTimeMillis();
        trialRequestInProgress=false;
        if(window.failureCount()>=failureThreshold){
            state= CircuitState.OPEN;
        }
    }

    public synchronized void recordSuccess(){
        window.reset();
        trialRequestInProgress = false;
        state= CircuitState.CLOSED;
    }


    public synchronized boolean allowRequest(){
        Long now = System.currentTimeMillis();

        if(state.equals(CircuitState.OPEN)){
            if(now-lastFailureTime>=backOffMillis){
                state = CircuitState.HALF_OPEN;
                trialRequestInProgress = false;
                return true;
            }
            return  false;
        }


        if(state.equals(CircuitState.HALF_OPEN)){
            if(trialRequestInProgress) return false;
            trialRequestInProgress=true; // ✅ allow ONE
            return true;
        }

        return true; // CLOSED
    }
}
