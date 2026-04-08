package org.bhupendra.year26.circuitBreakerWithQueue;

import java.util.ArrayDeque;
import java.util.Deque;


public class SlidingWindow {
    private final Long windowMillis;
    private final Deque<Long> failureTimestamps;

    public SlidingWindow(Long windowSize){
        this.windowMillis=windowSize;
        this.failureTimestamps=new ArrayDeque<>();
    }

    public synchronized int failureCount(){
        long now = System.currentTimeMillis();
        evictOld(now);
        return failureTimestamps.size();
    }

    public synchronized void recordFailure(){
        long now = System.currentTimeMillis();
        failureTimestamps.addLast(now);
        evictOld(now);
    }

    public synchronized void evictOld(long now){
        while(!failureTimestamps.isEmpty() && now-failureTimestamps.peekFirst()> windowMillis){
            failureTimestamps.pollFirst();
        }
    }


    public synchronized void reset(){
        failureTimestamps.clear();
    }

}
