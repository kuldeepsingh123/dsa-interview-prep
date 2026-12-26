package com.kuldeep.dsa.slidingwindow;

/**
 * 424. Longest Repeating Character Replacement (Medium): https://leetcode.com/problems/longest-repeating-character-replacement/
 *
 * Given a string s and an integer k, you may change any character of s to any other uppercase
 * letter at most k times. Return the length of the longest substring containing one repeated
 * letter you can get after these operations.
 *
 * Example 1: Input: s = "ABAB", k = 2  Output: 4  Explanation: replace both A's (or both B's)
 * Example 2: Input: s = "AABABBA", k = 1  Output: 4  Explanation: "AABA" -> "AAAA"
 *
 * Constraints: 1 <= s.length <= 10^5; s consists of uppercase English letters; 0 <= k <= s.length
 */
public final class LongestRepeatingCharacterReplacement {

    private LongestRepeatingCharacterReplacement() {
    }

    public static void main(String[] args){
        String str = "ABAB";
        int k = 2;
        System.out.println("Output = "+ characterReplacement(str, k));
    }

    public static int characterReplacement(String s, int k) {

        int left = 0;
        int freq = 0;
        int maxLength = 0;
        int[] arr = new int[26];
        for(int right = 0; right < s.length(); right++){
            freq = Math.max(freq, ++arr[s.charAt(right) - 'A']);
            if(right - left + 1 - freq > k){
                arr[s.charAt(left) - 'A']--;
                left++;
            }
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }


}
