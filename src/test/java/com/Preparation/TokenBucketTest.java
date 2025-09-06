package com.Preparation;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TokenBucketTest {

    @Test
    public void testBurstAndRefill() throws InterruptedException {
        TokenBucket bucket = new TokenBucket(5, 1);

        // First 5 requests should be allowed
        for (int i = 0; i < 5; i++) {
            assertTrue(bucket.allowRequest(), "Request " + (i+1) + " should be allowed");
        }

        // Next 2 requests should be rejected
        assertFalse(bucket.allowRequest(), "6th request should be rejected");
        assertFalse(bucket.allowRequest(), "7th request should be rejected");

        // Wait for 3 tokens to refill
        Thread.sleep(3000);

        // Next 3 requests should be allowed
        for (int i = 0; i < 3; i++) {
            assertTrue(bucket.allowRequest(), "Refilled request " + (i+1) + " should be allowed");
        }

        // Bucket should now be empty again
        assertFalse(bucket.allowRequest(), "Extra request should be rejected");
    }
}
