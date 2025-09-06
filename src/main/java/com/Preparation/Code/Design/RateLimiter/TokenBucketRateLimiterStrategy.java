package com.Preparation.Code.Design.RateLimiter;

public class TokenBucketRateLimiterStrategy implements IRateLimiterStrategy{
    private final int capacity, refillRate;
    private int currentTokens;
    private long lastRefillTime;

    public TokenBucketRateLimiterStrategy(int capacity, int refillRate) {
        this.capacity = capacity;
        this.refillRate = refillRate;
        this.currentTokens = capacity;
        this.lastRefillTime =  System.currentTimeMillis();
    }

    @Override
    public synchronized boolean allowRequest() {
        refill();

        if (currentTokens > 0) {
            currentTokens --;
            return true;
        }
        return false;
    }

    private void refill() {
        long timeElapsed = System.currentTimeMillis() -  lastRefillTime;
        int tokensToRefill = (int) (timeElapsed /1000 * refillRate);

        if (tokensToRefill >0) {
            this.currentTokens =  Math.min(capacity, currentTokens + tokensToRefill);
            this.lastRefillTime =  System.currentTimeMillis();
        }
    }
}
