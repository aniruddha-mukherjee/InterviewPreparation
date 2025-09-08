package com.Preparation.Code.Design.RateLimiter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RateLimiterServiceTest {

    @Test
    public void testBasic() {
        RateLimiterService rateLimiterService = RateLimiterService.getInstance();
        rateLimiterService.registerRateLimiter(new CustomerNamePolicyKey("customer1"), RateLimiterFactory.createRateLimiter(5,1, RateLimiterStrategyType.TOKEN_BUCKET));
        rateLimiterService.registerRateLimiter(new CustomerNamePolicyKey("customer2"), RateLimiterFactory.createRateLimiter(5,1, RateLimiterStrategyType.SLIDING_WINDOW));
        Request request = new Request("customer1", "US","/payment");

        assertTrue(rateLimiterService.allowRequest(request));
    }
}
