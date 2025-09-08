package com.Preparation.Code.Design.Experimentation;

import java.util.*;

public class FeatureFlag implements IFeatureFlag {
    private final String name;
    private final boolean defaultState;
    private int rolloutPercentage;
    private final Map<String, UserOverride> userOverrides;
    private final List<ITargetingStrategy> targetingRules;
    private final List<Variant> variants;
    private final String DEFAULT_VARIANT_ID_OFF = "Off";

    public FeatureFlag(String name, boolean defaultState, int rolloutPercentage, Map<String, UserOverride> userOverrides, List<ITargetingStrategy> targetingRules, List<Variant> variants ) {
        validateEnabledVariants(variants);
        this.name = name;
        this.defaultState = defaultState;
        this.rolloutPercentage = rolloutPercentage;

        //defensive copies for immutability
        this.userOverrides = Collections.unmodifiableMap(new HashMap<>(userOverrides));
        this.targetingRules = Collections.unmodifiableList(new ArrayList<>(targetingRules));
        this.variants = Collections.unmodifiableList(new ArrayList<>(variants));


    }

    public String getName() {
        return name;
    }

    public boolean isDefaultState() {
        return defaultState;
    }

    public int getRolloutPercentage() {
        return rolloutPercentage;
    }

    public void setRolloutPercentage(int rolloutPercentage) {
        this.rolloutPercentage = rolloutPercentage;
    }

    private void validateEnabledVariants(List<Variant> variants) {
        int sum = 0;
        for (Variant v: variants)
            sum+=v.getWeightInPercentage();
        if (sum!=100)
            throw new IllegalArgumentException();
    }

    @Override
    public boolean evaluateUser(User user) {
        //1st priority is user stickiness

        if (this.userOverrides.containsKey(user.getId())) {
           return this.userOverrides.get(user.getId()).isForceOn();
        }

        for (ITargetingStrategy rule : targetingRules) {
            if (rule.matches(user)) return true;
        }

        int hash = Math.abs(user.getId().hashCode() % 100);
        boolean shouldRollout = hash < rolloutPercentage;

        if (shouldRollout)
            return true;

        return defaultState;
    }

    @Override
    public String getVariant(User user) {
        if (user == null || user.getId() == null)
            return DEFAULT_VARIANT_ID_OFF;

        if (this.userOverrides.containsKey(user.getId())){
            UserOverride userOverride = this.userOverrides.get(user.getId());
            if (userOverride.isForceOff())
                return DEFAULT_VARIANT_ID_OFF;
            if(userOverride.isForcedVariant()) {
                Variant variant =  userOverride.getForcedVariantId();
                if (this.variants.contains(variant))
                    return variant.getId();
                else
                    return DEFAULT_VARIANT_ID_OFF;
            }
        }

        boolean enabledForUser =  false;
        for (ITargetingStrategy rule : targetingRules) {
            if (rule.matches(user)) {
                enabledForUser = true;
                break;
            }
        }

        if (enabledForUser) {
            int bucketVariant = Math.floorMod((this.name + ":" + user.getId()).hashCode(), 100);
            int cumulativeSum = 0;
            for (Variant variant : this.variants) {
                cumulativeSum += variant.getWeightInPercentage();
                if (bucketVariant < cumulativeSum)
                    return variant.getId();
            }
        }

            return DEFAULT_VARIANT_ID_OFF;
    }


}
