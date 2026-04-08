package org.bhupendra.year26.rateLimiter;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class RateLimitConfig {
    private int maxRequests;
    private long windowInSeconds;
}
