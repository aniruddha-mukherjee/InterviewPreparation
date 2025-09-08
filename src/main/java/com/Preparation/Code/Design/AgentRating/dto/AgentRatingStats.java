package com.Preparation.Code.Design.AgentRating.dto;

import com.Preparation.Code.Design.AgentRating.Agent;

public class AgentRatingStats {
    private final Agent agent;
    private final Double avgRating;
    private final Double medianRating;

    public AgentRatingStats(Agent agent, Double rating, Double median) {
        this.agent = agent;
        this.avgRating = rating;
        this.medianRating = median;
    }

    public Agent getAgent() {
        return agent;
    }

    public Double getAvgRating() {
        return avgRating;
    }

    public Double getMedianRating() {
        return medianRating;
    }
}
