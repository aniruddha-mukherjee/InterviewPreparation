package com.Preparation.Code.Design.RateLimiter;

public class DefaultRateLimiter implements IRateLimiter {
    private final IRateLimiterStrategy strategy ;

    public DefaultRateLimiter(IRateLimiterStrategy strategy) {
        this.strategy = strategy;
    }

    @Override
    public boolean allowRequest() {
        return this.strategy.allowRequest();
    }
}
