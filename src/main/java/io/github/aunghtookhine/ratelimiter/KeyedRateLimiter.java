package io.github.aunghtookhine.ratelimiter;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class KeyedRateLimiter {
    private final int limit;
    private final long windowMillis;
    private final Map<String, SlidingWindowLimiter> limiters = new ConcurrentHashMap<>();

    public KeyedRateLimiter(int limit, long windowMillis) {
        this.limit = limit;
        this.windowMillis = windowMillis;
    }

    public boolean tryAcquire(String key) {
        SlidingWindowLimiter limiter = limiters.computeIfAbsent(
                key,
                k -> new SlidingWindowLimiter(limit, windowMillis));
        return limiter.tryAcquire();
    }
}
