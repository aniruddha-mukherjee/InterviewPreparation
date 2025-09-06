package com.Preparation.Code.Design.Experimentation;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

public class FeatureFlagService {
    private final Map<String, FeatureFlag> featureFlags;

    private FeatureFlagService() {
        this.featureFlags = new ConcurrentHashMap<>();
    }

    public static FeatureFlagService getInstance() {
        return HOLDER.INSTANCE;
    }

    private static class HOLDER {
        private static final FeatureFlagService INSTANCE = new FeatureFlagService();
    }

    public void registerFlag(FeatureFlag flag) {
        this.featureFlags.putIfAbsent(flag.getName(), flag);
    }

    public void updateFlag(FeatureFlag featureFlag) {
        featureFlags.compute(featureFlag.getName(), (k, old) -> featureFlag);
    }

    public boolean isFeatureEnabled(String featureName, User user) {
        FeatureFlag featureFlag =  this.featureFlags.get(featureName);
        if (featureFlag != null)
            return featureFlag.evaluateUser(user);

        return false;

    }
}
