package com.Preparation.Code.Design.Experimentation;

import java.util.Map;

public class User {
    private final String id;
    private String Geo;
    private Map<String,String> properties;

    public User(String id) {
        this.id = id;
    }

    public User(String id, String geo) {
        this.id = id;
        Geo = geo;
    }

    public void setGeo(String geo) {
        this.Geo = geo;
    }

    public void setProperties(Map<String, String> properties) {
        this.properties = properties;
    }

    public String getId() {
        return id;
    }

    public String getGeo() {
        return Geo;
    }

    public Map<String, String> getProperties() {
        return properties;
    }
}
