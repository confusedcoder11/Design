package org.bhupendra.year26.rateLimiter;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public class SlidingWindowLogRateLimiter extends RateLimiter {
    private final ConcurrentHashMap<String, Queue<Long>> requestLog =
            new ConcurrentHashMap<>();


    public SlidingWindowLogRateLimiter(RateLimitConfig rateLimitConfig) {
        super(rateLimitConfig);
    }

    @Override
    public boolean allowRequest(String userId) {
        // get queue of req time stamp for that user
        // delete all req time which are in window from now()
        // if queue size less than restricted window size then allow  & add your timestamp
        // else nothing just return false

        Long now  = System.currentTimeMillis();
        AtomicBoolean allowed = new AtomicBoolean(false);

        requestLog.compute(userId , (id,log)->{
                if(log==null){
                    log=new LinkedList<>();
                }

                while(!log.isEmpty() && log.peek()-now>=rateLimitConfig.getWindowInSeconds()*1000) {
                    log.poll();
                }

                if(log.size()< rateLimitConfig.getMaxRequests()){
                    allowed.set(true);
                    log.add(now);
                }

                return  log;
        });

        return allowed.get();
    }
}
