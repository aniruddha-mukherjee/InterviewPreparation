package com.Preparation.Code.Design.RateLimiter;

public interface IPolicyKey {
    public String getKey();
    public boolean matches (Request request);
    public int getPriority();
}
