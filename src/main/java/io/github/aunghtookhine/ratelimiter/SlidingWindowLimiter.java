package io.github.aunghtookhine.ratelimiter;

import java.util.ArrayDeque;

public class SlidingWindowLimiter {
    private final int limit;
    private final long window;
    private final ArrayDeque<Long> times = new ArrayDeque<>();

    public SlidingWindowLimiter(int limit, long window) {
        this.limit = limit;
        this.window = window;
    }

    synchronized boolean tryAcquire() {
        long now =  System.nanoTime() / 1_000_000;
        return tryAcquire(now);
    }

    boolean tryAcquire(long now) {
        while(!times.isEmpty() && now - times.peekFirst() >= this.window) {
            times.pollFirst();
        }

        if (times.size() >= this.limit) {
            return false;
        }

        times.addLast(now);
        return true;
    }
}
