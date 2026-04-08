package org.bhupendra.year26.rateLimiter;

import java.util.HashMap;

public class RateLimiterService {
    private final HashMap<UserTier, RateLimiter> rateLimiters = new HashMap<>();

    public RateLimiterService() {
        rateLimiters.put(
                UserTier.FREE,
                RateLimiterFactory.createRateLimiter(
                        RateLimitType.FIXED_WINDOW,
                        new RateLimitConfig(10,60)
                )
        );

        rateLimiters.put(
                UserTier.PREMIUM,
                RateLimiterFactory.createRateLimiter(
                        RateLimitType.SLIDING_WINDOW_LOG,
                        new RateLimitConfig(100,60)
                )
        );
    }



    public boolean allowRequest(User user) {
        RateLimiter rateLimiter = rateLimiters.get(user.getUserTier());
        if (rateLimiter == null) {
            System.err.println("No rate limiting for such user tier " + user.getUserTier());
        }
        return rateLimiter.allowRequest(user.getUserId());
    }
}
