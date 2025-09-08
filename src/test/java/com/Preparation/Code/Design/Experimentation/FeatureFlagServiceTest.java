package com.Preparation.Code.Design.Experimentation;

import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class FeatureFlagServiceTest {

    @Test
    public void basicTest() {
        Variant variant1 = new Variant("oldUI", 50);
        Variant variant2 = new Variant("newUI", 50);
        // create enabledVariants that split enabled cohort 50/50
        List<Variant> enabledVariants = Arrays.asList(
                variant1,
                variant2
        );

        Map<String, UserOverride> overrides = new HashMap<>();

        overrides.put("user-123", new UserOverride(variant2));
        List<ITargetingStrategy> rules = Collections.emptyList();

// enabledPercentage = 50 (turn off 50% first); defaultVariantId = "off"
        FeatureFlag f = new FeatureFlag(
                "ui-experiment",
                 false,
                 50,
                overrides,
                rules,
                enabledVariants
        );
        FeatureFlagService.getInstance().registerFlag(f);

        User user = new User("user-123", "US");
        String variantName = FeatureFlagService.getInstance().getVariant("ui-experiment", user); // "off" | "oldUI" | "newUI"

        assertEquals("newUI", variantName);

        User user2 = new User("sas", "US");
        String variantName2 = FeatureFlagService.getInstance().getVariant("ui-experiment", user2); // "off" | "oldUI" | "newUI"
        assertEquals("oldUI", variantName2);

    }
}
