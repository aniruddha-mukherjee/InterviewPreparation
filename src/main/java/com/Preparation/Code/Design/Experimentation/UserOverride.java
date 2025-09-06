package com.Preparation.Code.Design.Experimentation;

public class UserOverride {
    enum OverrideType { FORCE_ON, FORCE_OFF, FORCE_VARIANT }
    private final OverrideType overrideType;
    private final Variant forcedVariant;

    public UserOverride(OverrideType overrideType) {
        this.overrideType = overrideType;
        this.forcedVariant = null;
    }

    public UserOverride(Variant forcedVariantId) {
        this.overrideType = OverrideType.FORCE_VARIANT;
        this.forcedVariant = forcedVariantId;
    }

    public boolean isForceOn() {
        return this.overrideType == OverrideType.FORCE_ON;
    }

    public boolean isForceOff() {
        return this.overrideType == OverrideType.FORCE_OFF;
    }

    public boolean isForcedVariant() {
        return this.overrideType == OverrideType.FORCE_VARIANT;
    }

    public Variant getForcedVariantId() {
        return forcedVariant;
    }
}

