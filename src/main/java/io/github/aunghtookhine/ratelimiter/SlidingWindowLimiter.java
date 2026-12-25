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

    public static void main(String[] args) {
        SlidingWindowLimiter limiter = new SlidingWindowLimiter(2, 10);

        System.out.println("1s  → " + limiter.tryAcquire(1));
        System.out.println("4s  → " + limiter.tryAcquire(4));
        System.out.println("6s  → " + limiter.tryAcquire(6));
        System.out.println("8s  → " + limiter.tryAcquire(8));
        System.out.println("11s  → " + limiter.tryAcquire(11));
        System.out.println("14s  → " + limiter.tryAcquire(14));
        System.out.println("25s  → " + limiter.tryAcquire(25));
    }
}
