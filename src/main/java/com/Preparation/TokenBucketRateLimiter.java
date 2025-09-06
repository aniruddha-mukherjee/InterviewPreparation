package com.Preparation;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TokenBucketRateLimiter {
    private final int capacity;
    private final int refillRate;
    private final Map<String,TokenBucket> userBuckets;

    public TokenBucketRateLimiter(int refillRate, int capacity) {
        this.refillRate = refillRate;
        this.capacity = capacity;
        this.userBuckets = new ConcurrentHashMap<>();
    }

    public boolean allowRequest(String userId) {
        TokenBucket tokenBucket = userBuckets.computeIfAbsent(userId,(k) -> {
            return new TokenBucket(capacity,refillRate);
        });
        return tokenBucket.allowRequest();
    }
}
