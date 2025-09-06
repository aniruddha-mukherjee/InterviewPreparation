package com.Preparation;

public class TokenBucket {
    private final int capacity;
    private final int refillRate;
    private long lastRefillTime;
    private int currentTokens;

    public TokenBucket(int capacity, int refillRate) {
        this.capacity = capacity;
        this.refillRate = refillRate;
        lastRefillTime = System.currentTimeMillis();
        currentTokens = capacity;
    }

    public synchronized boolean allowRequest() {
        refill();
        if (this.currentTokens <= 0)
            return false;
        else {
            this.currentTokens--;
        }
        return true;
    }

    private void refill() {
        long elapsedTime =  (System.currentTimeMillis() - lastRefillTime);
        int tokesToAdd = (int) elapsedTime/1000 * this.refillRate;
        if (tokesToAdd <= 0)
            return;
        this.currentTokens = Math.min(this.capacity, currentTokens+tokesToAdd);
        lastRefillTime =  System.currentTimeMillis();
    }
}

