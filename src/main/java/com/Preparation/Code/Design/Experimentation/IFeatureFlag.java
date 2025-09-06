package com.Preparation.Code.Design.Experimentation;

public interface IFeatureFlag {
    public boolean evaluateUser(User user);
    public String getVariant(User user);
}
