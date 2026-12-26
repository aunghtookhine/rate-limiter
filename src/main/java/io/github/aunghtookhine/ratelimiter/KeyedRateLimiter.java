package io.github.aunghtookhine.ratelimiter;

import java.util.HashMap;
import java.util.Map;

public class KeyedRateLimiter {
    private final int limit;
    private final long windowMillis;
    private final Map<String, SlidingWindowLimiter> limiters = new HashMap<>();

    public KeyedRateLimiter(int limit, long windowMillis) {
        this.limit = limit;
        this.windowMillis = windowMillis;
    }

    public boolean tryAcquire(String key) {
        SlidingWindowLimiter limiter = limiters.get(key);
        if (limiter == null) {
            limiter =  new SlidingWindowLimiter(limit, windowMillis);
            limiters.put(key, limiter);
        }
        return limiter.tryAcquire();
    }
}
