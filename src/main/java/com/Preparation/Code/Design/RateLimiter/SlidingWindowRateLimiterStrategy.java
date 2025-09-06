package com.Preparation.Code.Design.RateLimiter;

import java.util.Deque;
import java.util.LinkedList;

public class SlidingWindowRateLimiterStrategy implements IRateLimiterStrategy{
    private final int maxRequests;
    private final int windowInSeconds;

    private final Deque<Long> requestTimestamps;

    public SlidingWindowRateLimiterStrategy(int maxRequests, int windowInSeconds) {
        this.maxRequests = maxRequests;
        this.windowInSeconds = windowInSeconds;
        requestTimestamps = new LinkedList<>();
    }

    @Override
    public synchronized boolean allowRequest() {
        long now = System.currentTimeMillis();
        Long windowStart = now - windowInSeconds * 1000;

        while (!requestTimestamps.isEmpty() && requestTimestamps.peekFirst() < windowStart) {
            requestTimestamps.pollFirst();
        }

        if (requestTimestamps.size() <maxRequests) {
            requestTimestamps.addLast(now);
            return true;
        }

        return false;
    }
}
