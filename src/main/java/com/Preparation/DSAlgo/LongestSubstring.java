package com.Preparation.DSAlgo;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstring {
    public static String longestSubstringWithoutRepeating(String s) {
        if (s==null || s.isEmpty())
            return "";

        int maxLength=0, left = 0, startOfLongestWindow= 0;

        Map<Character, Integer> lastSeen = new HashMap<>();

        for (int right=0;right <s.length();right++) {
            Character nextChar =  s.charAt(right);
            if (lastSeen.containsKey(nextChar) && lastSeen.get(nextChar) >= left) {
                left = lastSeen.get(nextChar) + 1 ;
            }
            int lengthOfSubstring = length(left, right);
            lastSeen.put(nextChar, right);

            if ( lengthOfSubstring> maxLength) {
                maxLength = lengthOfSubstring;
                startOfLongestWindow = left;
            }

        }

        return s.substring(startOfLongestWindow, startOfLongestWindow+maxLength);
    }

    private static int length (int left, int right) {
        return right - left + 1;
    }


}
