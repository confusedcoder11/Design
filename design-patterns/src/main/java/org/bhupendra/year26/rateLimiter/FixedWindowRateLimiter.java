package org.bhupendra.year26.rateLimiter;

import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public class FixedWindowRateLimiter extends RateLimiter {
    // need to keep count of request in fixed window
    // first compute the window
    // then req counts in that window
    // reset req counts for that user if this request lying in new window
    private final ConcurrentHashMap<String, Integer> reqCounts = new ConcurrentHashMap<>();
    private final HashMap<String,Long> windowStart = new HashMap<>();

    public FixedWindowRateLimiter(RateLimitConfig config) {
        super(config);
    }

    @Override
    public boolean allowRequest(String userId) {
        AtomicBoolean allowed = new AtomicBoolean(false);

        Long currReqWindow = System.currentTimeMillis()/1000 / rateLimitConfig.getWindowInSeconds();

        reqCounts.compute(userId, (id,reqCount)->{
            Long lastReqWindow = windowStart.getOrDefault(id,currReqWindow);

            if(!Objects.equals(lastReqWindow, currReqWindow)){
                allowed.set(true);
                windowStart.put(id,currReqWindow);
                return 1;
            }

            if(reqCount==null) return 0;

            if(reqCount<rateLimitConfig.getMaxRequests()){
                allowed.set(true);
                return reqCount+1;
            }


            return reqCount;
        });


        return allowed.get();
    }
}
