package com.Preparation.Code.Design.RateLimiter;

public class GeoPolicyKey extends CustomerNamePolicyKey {

    private final String location;

    public GeoPolicyKey(String customerId, String location) {
        super(customerId);
        this.location = location;
    }

    @Override
    public String getKey() {
        return this.getCustomerId() + this.location;
    }

    @Override
    public boolean matches(Request request) {
        return this.getCustomerId().equalsIgnoreCase(request.getCustomerId()) && this.location.equalsIgnoreCase(request.getGeo());
    }

    public int getPriority() {
        return 2;
    }
}
