package com.Preparation.Code.Design.RateLimiter;

public class Request {
    private final String customerId;
    private final String geo; // optional
    private final String endpoint; // optional

    public String getCustomerId() {
        return customerId;
    }

    public String getGeo() {
        return geo;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public Request(String customerId, String geo, String endpoint) {
        this.customerId = customerId;
        this.geo = geo;
        this.endpoint = endpoint;
    }
}
