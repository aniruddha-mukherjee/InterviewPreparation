package com.Preparation.Code.Design.AgentRating;

import com.Preparation.Code.Design.AgentRating.dto.AgentRatingStats;

import java.util.*;
import java.util.stream.Collectors;

public class TicketingSystem {

    private static class Holder{
        private static final TicketingSystem INSTANCE = new TicketingSystem();
    }

    public static TicketingSystem getInstance() {
        return Holder.INSTANCE;
    }

    private final Map<String, Agent> idToAgent;
    private final Map<Agent,AgentRating> agentToRating;

    public TicketingSystem() {
        this.idToAgent = new HashMap<>();
        this.agentToRating= new HashMap<>();
    }

    public void addAgent(Agent agent) {
        this.idToAgent.putIfAbsent(agent.getName(), agent);
    }


    //TC: SC:
    public void rateAgent(String agentName, int rating) {
        Agent agent = this.idToAgent.get(agentName);
        if (agent == null)
            return; //throw illegal agent exception

       this.agentToRating.putIfAbsent(agent, new AgentRating());
       AgentRating agentRating =  this.agentToRating.get(agent);
        agentRating.giveRating(rating);
    }


    //TC: SC:
    public List<AgentRatingStats> getAllRatings() {
        List<AgentRatingStats> agentRatings = this.agentToRating.entrySet().stream().map(e -> {
            Agent agent = e.getKey();
            AgentRating agentRating = e.getValue();
            return new AgentRatingStats(agent,agentRating.getAverageRating(), agentRating.getMedianRating());
        }).sorted(Comparator.comparingDouble(AgentRatingStats::getAvgRating).reversed().thenComparing(Comparator.comparingDouble(AgentRatingStats::getMedianRating).reversed())).collect(Collectors.toList());

        /*for(Map.Entry<Agent, AgentRating> entry: this.agentToRating.entrySet()){
            Agent agent  = entry.getKey();
            Double avgRating = entry.getValue().getAverageRating();
            AgentRatingStats ar = new AgentRatingStats(agent, avgRating, entry.getValue().getMedianRating());
            agentRatings.add(ar);
        }

        agentRatings.sort((a,b) -> {
            int diff = (int)  (b.getRating() - a.getRating());
            if (diff == 0)
                return (int) (b.getMedian() -  a.getMedian());
            return diff;
        });*/




        return agentRatings;
    }

}


