package com.Preparation.Code.Design.RateLimiter;

import org.junit.jupiter.api.Test;

public class RateLimiterServiceTest {

    @Test
    public void testBasic() {
        RateLimiterService rateLimiterService = RateLimiterService.getInstance();
        rateLimiterService.registerRateLimiter(new CustomerNamePolicyKey("customer1"), new DefaultRateLimiter(new TokenBucketRateLimiterStrategy(5,1)));
        rateLimiterService.registerRateLimiter(new CustomerNamePolicyKey("customer2"), new DefaultRateLimiter(new SlidingWindowRateLimiterStrategy(5,1)));
    }
}
