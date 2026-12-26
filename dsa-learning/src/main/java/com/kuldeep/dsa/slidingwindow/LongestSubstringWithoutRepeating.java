package com.kuldeep.dsa.slidingwindow;

import java.util.HashMap;
import java.util.Map;

/**
 * Longest Substring Without Repeating Characters (LeetCode 3, Medium)
 *
 * Implement:
 *   - lengthOfLongestSubstring: the length of the longest substring with no repeated character;
 *   - longestSubstring: that substring itself (the first one if several have the same length).
 *
 * Example 1:
 *   Input:  "abcabcbb"
 *   Output: 3, "abc"
 * Example 2:
 *   Input:  "pwwkew"
 *   Output: 3, "wke"   ("pwke" is a subsequence, not a substring)
 * Example 3:
 *   Input:  "bbbbb"
 *   Output: 1, "b"
 *
 * Constraints:
 *   - Any characters, including spaces, digits and symbols.
 *   - null or "" gives 0 and "".
 */
public final class LongestSubstringWithoutRepeating {

    private LongestSubstringWithoutRepeating() {
    }

    public static void main(String[] args){
        String str = "abcabcbb";
        System.out.println("Output = "+ lengthOfLongestSubstring(str));
        System.out.println("Output = "+ longestSubstring(str));
    }

    /** Length of the longest substring without repeats. */
    public static int lengthOfLongestSubstring(String text) {
        if(text == null || text.isEmpty()){
            return 0;
        }

        int left = 0;
        int longesSub = 0;
        Map<Character, Integer> seen = new HashMap<>();
        for(int right =0; right < text.length(); right++){
            char c = text.charAt(right);
            Integer index = seen.get(c);
            if(index != null && index >= left){
                left = index + 1;
            }
            seen.put(c, right);
            if(right - left + 1 > longesSub){
                longesSub = right - left + 1;
            }
        }

        return longesSub;
    }

    /** The first longest substring without repeats. */
    public static String longestSubstring(String text) {
        if(text == null || text.isEmpty()){
            return "";
        }

        int left = 0;
        int start = 0;
        int longestStrLength =0 ;
        Map<Character, Integer> seen = new HashMap<>();
        for(int right = 0; right < text.length(); right++){
            char ch = text.charAt(right);
            Integer index = seen.get(ch);
            if(index != null && index >= left){
                left = index + 1;
            }
            seen.put(ch, right);
            if(right - left + 1 > longestStrLength){
                longestStrLength = right - left + 1;
                start = left;
            }
        }

        return text.substring(start, longestStrLength+start);
    }
}
