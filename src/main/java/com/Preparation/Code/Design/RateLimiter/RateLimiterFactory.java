package com.Preparation.Code.Design.RateLimiter;

public class RateLimiterFactory {
    public static IRateLimiter createRateLimiter(int capacity, int refillWindowSize, RateLimiterStrategyType strategyType) {
        IRateLimiterStrategy strategy;

        switch (strategyType) {
            case SLIDING_WINDOW : strategy = new SlidingWindowRateLimiterStrategy(capacity, refillWindowSize); break;
            case TOKEN_BUCKET: strategy = new TokenBucketRateLimiterStrategy(capacity,refillWindowSize); break;
            default: strategy = new TokenBucketRateLimiterStrategy(capacity,refillWindowSize); break;
        }

        return new DefaultRateLimiter(strategy);
    }
}
