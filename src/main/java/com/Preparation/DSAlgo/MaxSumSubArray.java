package com.Preparation.DSAlgo;

public class MaxSumSubArray {

    public static int maxSumSubarray(int arr[]) {
        if (arr == null || arr.length ==0)
            return 0;

        int maxSoFar = arr[0];
        int maxEndingHere = arr[0];

        for (int i=1;i<arr.length;i++) {
            maxEndingHere =  Math.max(arr[i], maxEndingHere + arr[i]);
            maxSoFar =  Math.max(maxSoFar, maxEndingHere);
        }

        return maxSoFar;

    }
}
