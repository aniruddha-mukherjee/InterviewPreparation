package com.Preparation.Code.Design.RateLimiter;

public interface IRateLimiterStrategy {
    public boolean allowRequest();
}
