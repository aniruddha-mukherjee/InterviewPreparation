package com.Preparation.Code.Design.Experimentation;

public class Variant {
    private final String id;
    private final int weightInPercentage;

    public Variant(String id, int weightInPercentage) {
        if (id == null || id.isEmpty())
            throw new IllegalArgumentException();
        if (weightInPercentage<= 0 || weightInPercentage > 100)
            throw new IllegalArgumentException();
        this.id = id;
        this.weightInPercentage = weightInPercentage;
    }

    public String getId() {
        return id;
    }

    public int getWeightInPercentage() {
        return weightInPercentage;
    }
}
