package com.Preparation.Code.Design.Experimentation;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FeatureFlagServiceTest {

    @Test
    public void basicTest() {
        FeatureFlagService featureFlagService = FeatureFlagService.getInstance();

        FeatureFlag newUIFeatureFlag = new FeatureFlag(
                "UI_V2",
                false,
                95,
                Map.of(
                        "support", new UserOverride(UserOverride.OverrideType.FORCE_ON),
                        "hv_customer_US", new UserOverride(UserOverride.OverrideType.FORCE_OFF)
                ),
                List.of(
                        new GeoRolloutStrategy(Set.of("US"), 50),
                        new GeoRolloutStrategy(Set.of("India"), 10)
                )
        );

        featureFlagService.registerFlag(newUIFeatureFlag);

        FeatureFlag newBackendFeatureFlag = new FeatureFlag(
                "Backend_V2",
                false,
                95,
                Map.of(
                        "support", new UserOverride(UserOverride.OverrideType.FORCE_ON),
                        "hv_customer_IN", new UserOverride(UserOverride.OverrideType.FORCE_OFF)
                ),
                List.of(
                        new GeoRolloutStrategy(Set.of("India"), 50),
                        new GeoRolloutStrategy(Set.of("US"), 10)
                )
        );

        featureFlagService.registerFlag(newUIFeatureFlag);

        User user_US = new User("u1","US");

        User support_in = new User("support", "India");

        User hv_customer_US = new User("hv_customer_US", "US");

        User hv_customer_IN = new User("hv_customer_IN", "India");

        User user_India = new User("u2","India");


        assertTrue(featureFlagService.isFeatureEnabled("UI_V2", user_US));
        assertTrue(featureFlagService.isFeatureEnabled("UI_V2", support_in));
        assertFalse(featureFlagService.isFeatureEnabled("UI_V2", hv_customer_US));
        assertFalse(featureFlagService.isFeatureEnabled("UI_V2", hv_customer_IN));
        assertFalse(featureFlagService.isFeatureEnabled("UI_V2", user_India));

        assertFalse(featureFlagService.isFeatureEnabled("UI_V2", user_US));
        assertTrue(featureFlagService.isFeatureEnabled("Backend_V2", support_in));
        assertFalse(featureFlagService.isFeatureEnabled("Backend_V2", hv_customer_US));
        assertFalse(featureFlagService.isFeatureEnabled("Backend_V2", hv_customer_IN));
        assertTrue(featureFlagService.isFeatureEnabled("UI_V2", user_India));
    }
}
