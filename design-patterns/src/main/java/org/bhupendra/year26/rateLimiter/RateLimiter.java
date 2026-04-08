package org.bhupendra.year26.rateLimiter;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public abstract class RateLimiter {
    protected RateLimitConfig rateLimitConfig;

    public abstract boolean allowRequest(String userId);
}
