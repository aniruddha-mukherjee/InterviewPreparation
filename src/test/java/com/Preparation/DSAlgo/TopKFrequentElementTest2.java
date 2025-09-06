package com.Preparation.DSAlgo;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TopKFrequentElementTest2 {

    @Test
    public void testOneElement() {
        int nums[] ={1};
        int k = 1;
        List<Integer> expectedResults = TopKFrequentElements.topKFrequent(nums, k);
        assertTrue(expectedResults.containsAll(Arrays.asList(1)));
    }

    @Test
    public void testTwoElement() {
        int nums[] ={1,2};
        int k = 2;
        List<Integer> expectedResults = TopKFrequentElements.topKFrequent(nums, k);
        assertTrue(expectedResults.containsAll(Arrays.asList(1,2)));
    }

    @Test
    public void testTwoElementBasicOrdering() {
        int nums[] ={1,2,2};
        int k = 2;
        List<Integer> expectedResults = TopKFrequentElements.topKFrequent(nums, k);
        assertTrue(expectedResults.containsAll(Arrays.asList(2,1)));
    }
}
