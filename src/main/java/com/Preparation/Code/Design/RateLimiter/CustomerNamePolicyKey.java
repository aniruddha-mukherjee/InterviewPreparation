package com.Preparation.Code.Design.RateLimiter;

public class CustomerNamePolicyKey implements IPolicyKey{
    private final String customerId;

    public CustomerNamePolicyKey(String customerId) {
        this.customerId = customerId;
    }

    @Override
    public String getKey() {
        return customerId;
    }

    public String getCustomerId() {
        return customerId;
    }

    @Override
    public boolean matches(Request request) {
        return  this.customerId.equalsIgnoreCase(request.getCustomerId());
    }

    @Override
    public int getPriority() {
        return 1;
    }
}
