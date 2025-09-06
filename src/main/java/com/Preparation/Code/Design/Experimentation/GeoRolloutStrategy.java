package com.Preparation.Code.Design.Experimentation;

import java.util.Set;

public class GeoRolloutStrategy implements ITargetingStrategy {
    private final Set<String> allowedLocations;
    private final int rolloutPercentage;


    public GeoRolloutStrategy(Set<String> allowedLocations, int rolloutPercentage) {
        this.allowedLocations = allowedLocations;
        this.rolloutPercentage = rolloutPercentage;
    }

    @Override
    public boolean matches(User user) {
        if (allowedLocations.contains(user.getGeo())) {
            int hash = Math.abs(user.getId().hashCode() % 100);
            if (hash < rolloutPercentage)
                return true;
        }
        return false;
    }
}
