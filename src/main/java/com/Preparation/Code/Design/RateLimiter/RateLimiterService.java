package com.Preparation.Code.Design.RateLimiter;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class RateLimiterService {
    private static class Holder {
        private static final RateLimiterService INSTANCE = new RateLimiterService();
    }

    private final Map<IPolicyKey, IRateLimiter> rateLimiters;

    private RateLimiterService() {
        this.rateLimiters = new ConcurrentHashMap<>();
    }

    public static RateLimiterService getInstance() {
       return Holder.INSTANCE;
    }

    public void registerRateLimiter(IPolicyKey policyKey, IRateLimiter rateLimiter) {
        rateLimiters.put(policyKey, rateLimiter);
    }

    public void unregisterRateLimiter(IPolicyKey policyKey) {
        rateLimiters.remove(policyKey);
    }

    public boolean allowRequest(Request request) {

        List<IPolicyKey> sortedKeys = rateLimiters.keySet()
                .stream()
                .sorted((k1, k2) -> Integer.compare(k2.getPriority(), k1.getPriority())) // descending
                .collect(Collectors.toList());

        for(IPolicyKey iPolicyKey: sortedKeys) {
            if(iPolicyKey.matches(request)) {
                IRateLimiter rateLimiter =  rateLimiters.get(iPolicyKey);
                if (rateLimiter != null)
                    return rateLimiter.allowRequest();
            }
        }
        return true;
    }
}
