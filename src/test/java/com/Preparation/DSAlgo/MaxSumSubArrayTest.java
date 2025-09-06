package com.Preparation.DSAlgo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MaxSumSubArrayTest {

    @Test
    public void testBasic() {
        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        int maxSum = MaxSumSubArray.maxSumSubarray(nums);

        assertEquals(6, maxSum);
    }
}
