package org.bhupendra.year26.rateLimiter;

public class RateLimiterFactory {
    public static RateLimiter createRateLimiter(
            RateLimitType rateLimitType, RateLimitConfig config
    ){
        switch (rateLimitType) {
            case FIXED_WINDOW:
                return new FixedWindowRateLimiter(config);
            case SLIDING_WINDOW_LOG:
                return new SlidingWindowLogRateLimiter(config);
            case TOKEN_BUCKET:
                return new TokenBucketRateLimiter(config);
            default:
                throw new IllegalArgumentException("Invalid rateLimitType");
        }
    }
}
