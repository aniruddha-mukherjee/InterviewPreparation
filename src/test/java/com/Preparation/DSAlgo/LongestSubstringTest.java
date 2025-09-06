package com.Preparation.DSAlgo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LongestSubstringTest {

    @Test
    public void emptyStringTest() {
        String substring = LongestSubstring.longestSubstringWithoutRepeating("");

        assertEquals("", substring);
    }

    @Test
    public void StringTest() {
        String substring = LongestSubstring.longestSubstringWithoutRepeating("pwwkew");

        assertEquals("wke", substring);
    }
}
