package com.Preparation.DSAlgo;

import org.junit.jupiter.api.Test;
import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

class VoteAlgorithmTest {

    @Test
    void testExampleCase() {
        List<List<String>> votes = Arrays.asList(
                Arrays.asList("A", "B", "C"),
                Arrays.asList("A", "C", "D"),
                Arrays.asList("D", "A", "C")
        );
        List<String> expected = Arrays.asList("A", "D", "C", "B");
        assertEquals(expected, VoteAlgorithm.rankCandidates(votes));
    }

    @Test
    void testSingleVote() {
        List<List<String>> votes = Arrays.asList(
                Arrays.asList("X", "Y", "Z")
        );
        List<String> expected = Arrays.asList("X", "Y", "Z");
        assertEquals(expected, VoteAlgorithm.rankCandidates(votes));
    }

    @Test
    void testTieScores() {
        List<List<String>> votes = Arrays.asList(
                Arrays.asList("M", "N"),
                Arrays.asList("N", "M")
        );
        // both M and N should tie; depending on tie-break rule
        List<String> result = VoteAlgorithm.rankCandidates(votes);
        System.out.println("Tie result: " + result);
        // don't assert exact order, just check both appear
        assertEquals(new HashSet<>(Arrays.asList("M", "N")), new HashSet<>(result));
    }

    @Test
    void testEmptyVotes() {
        List<List<String>> votes = new ArrayList<>();
        List<String> expected = new ArrayList<>();
        assertEquals(expected, VoteAlgorithm.rankCandidates(votes));
    }

    @Test
    void compareTo() {
        Integer a= 1,b=2;
        assertEquals(-1,a.compareTo(b) );
    }
}

