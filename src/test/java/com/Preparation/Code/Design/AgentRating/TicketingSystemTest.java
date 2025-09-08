package com.Preparation.Code.Design.AgentRating;

import com.Preparation.Code.Design.AgentRating.dto.AgentRatingStats;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TicketingSystemTest {

    @Test
    public void basicTest() {
        TicketingSystem ticketingSystem = new TicketingSystem();

        Agent agent1 = new Agent("a1");

        ticketingSystem.addAgent(agent1);
        ticketingSystem.rateAgent(agent1.getName(), 1);
        ticketingSystem.rateAgent(agent1.getName(), 5);

        List<AgentRatingStats> ratings  = ticketingSystem.getAllRatings();

        assertEquals("a1", ratings.get(0).getAgent().getName());

        // average of [1,5] == 3.0
        assertEquals(3.0, (double) ratings.get(0).getAvgRating(), 0.01);
    }

    @Test
    public void sortingByAverageThenMedian() {
        TicketingSystem ticketingSystem = new TicketingSystem();

        // Agent A: two 5's => avg 5.0
        Agent a = new Agent("a");
        ticketingSystem.addAgent(a);
        ticketingSystem.rateAgent(a.getName(), 5);
        ticketingSystem.rateAgent(a.getName(), 5);

        // Agent B: [5,4] => avg 4.5
        Agent b = new Agent("b");
        ticketingSystem.addAgent(b);
        ticketingSystem.rateAgent(b.getName(), 5);
        ticketingSystem.rateAgent(b.getName(), 4);

        // Agent C: [4,4,5] => avg ~4.3333
        Agent c = new Agent("c");
        ticketingSystem.addAgent(c);
        ticketingSystem.rateAgent(c.getName(), 4);
        ticketingSystem.rateAgent(c.getName(), 4);
        ticketingSystem.rateAgent(c.getName(), 5);

        List<AgentRatingStats> ratings = ticketingSystem.getAllRatings();

        // Expected descending by average: a (5.0), b (4.5), c (~4.333)
        assertEquals("a", ratings.get(0).getAgent().getName());
        assertEquals("b", ratings.get(1).getAgent().getName());
        assertEquals("c", ratings.get(2).getAgent().getName());

        // sanity checks on numeric ordering
        assertEquals(true, ratings.get(0).getAvgRating() >= ratings.get(1).getAvgRating());
        assertEquals(true, ratings.get(1).getAvgRating() >= ratings.get(2).getAvgRating());
    }

    @Test
    public void medianTieBreakWhenAveragesEqual() {
        TicketingSystem ticketingSystem = new TicketingSystem();

        // Both D and E will have same average (13/3 ~= 4.333...), but different medians:
        // D: [5,5,3] => median 5
        Agent d = new Agent("d");
        ticketingSystem.addAgent(d);
        ticketingSystem.rateAgent(d.getName(), 5);
        ticketingSystem.rateAgent(d.getName(), 5);
        ticketingSystem.rateAgent(d.getName(), 3);

        // E: [4,4,5] => median 4
        Agent e = new Agent("e");
        ticketingSystem.addAgent(e);
        ticketingSystem.rateAgent(e.getName(), 4);
        ticketingSystem.rateAgent(e.getName(), 4);
        ticketingSystem.rateAgent(e.getName(), 5);

        List<AgentRatingStats> ratings = ticketingSystem.getAllRatings();

        // When averages tie, expect higher median first: d before e
        assertEquals("d", ratings.get(0).getAgent().getName());
        assertEquals("e", ratings.get(1).getAgent().getName());

        // verify medians numerically
        assertEquals(5.0, (double) ratings.get(0).getMedianRating(), 0.01);
        assertEquals(4.0, (double) ratings.get(1).getMedianRating(), 0.01);
    }
}
