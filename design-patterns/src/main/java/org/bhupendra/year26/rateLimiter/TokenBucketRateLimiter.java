package org.bhupendra.year26.rateLimiter;

import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;


/**
 * Problem : There can be sudden burst in traffic for some time & in other time system will be idle
 * because requests will not be allowed
 * **/

public class TokenBucketRateLimiter extends RateLimiter {
    private final ConcurrentHashMap<String,Integer> tokens = new ConcurrentHashMap<>();
    private final HashMap<String,Long> lastFillingTime = new HashMap<>();

    public TokenBucketRateLimiter(RateLimitConfig rateLimitConfig) {
        super(rateLimitConfig);
    }

    @Override
    public boolean allowRequest(String userId) {
        AtomicBoolean allowed = new AtomicBoolean(false);
        Long now = System.currentTimeMillis();

//        Synchronizes operations based on userID using compute function or synchronized blocks to ensure
//        that simultaneous requests from the same user are processed one by one,
//        preventing race conditions and ensuring accurate counts.
        tokens.compute(
                userId, (id, token) ->{
                    // since we don't have scheduler for filling the bucket
                    // we will fill the tokens before consuming, based on when it was filled last time
                    int currentTokens = refill(userId,now);

                    if(currentTokens>0){
                        allowed.set(true);
                        return currentTokens-1; // used one token
                    }else{
                        return currentTokens; // remain as 0
                    }
                }
        );


        return allowed.get();
    }

    private int refill(String userId, Long now) {
        // compute rate
        // difference from time
        // rate*time = tokens
        // computes its min with most allowed token in bucket

        // how much seconds for one token
        double fillRate  = (double) rateLimitConfig.getWindowInSeconds()/rateLimitConfig.getMaxRequests();

        Long escapedTimeInSeconds =  (now - lastFillingTime.getOrDefault(userId,now))/1000;

        int refillTokens = (int) (escapedTimeInSeconds / fillRate);

        int currentTokens = tokens.getOrDefault(userId,rateLimitConfig.getMaxRequests());

        currentTokens = Math.min(currentTokens,currentTokens+refillTokens);

        if(refillTokens>0){
            lastFillingTime.put(userId,now);
        }

        return currentTokens;
    }
}
