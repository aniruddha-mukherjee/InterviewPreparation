package com.Preparation;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TokenBucketRateLimiterTest {

    @Test
    public void testBasic() throws InterruptedException{
        TokenBucketRateLimiter limiter = new TokenBucketRateLimiter(1, 2);

        assertTrue(limiter.allowRequest("ani"));
        assertTrue(limiter.allowRequest("ani"));
        assertTrue(limiter.allowRequest("rash"));
        assertFalse(limiter.allowRequest("ani"));
        assertTrue(limiter.allowRequest("rash"));
        assertFalse(limiter.allowRequest("rash"));

        Thread.sleep(1000);

        assertTrue(limiter.allowRequest("ani"));
        assertTrue(limiter.allowRequest("rash"));


    }
}
