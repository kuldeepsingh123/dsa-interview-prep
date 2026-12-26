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
 *
 * Approach: Variable sliding window with letter counts. A window is valid when
 * size - (count of its most frequent letter) <= k. Grow right; when invalid, move left by one.
 * maxFreq is never decreased: a stale value cannot produce a wrong longer answer, because the
 * window only grows past its best size when a letter really reaches a higher count.
 * Time: O(n)  Space: O(1)
 */
public final class LongestRepeatingCharacterReplacement {

    private LongestRepeatingCharacterReplacement() {
    }

    public static int characterReplacement(String s, int k) {
        int[] count = new int[26];
        int left = 0;
        int maxFreq = 0;
        int best = 0;
        for (int right = 0; right < s.length(); right++) {
            maxFreq = Math.max(maxFreq, ++count[s.charAt(right) - 'A']);
            if (right - left + 1 - maxFreq > k) { // more than k letters would need replacing
                count[s.charAt(left) - 'A']--;
                left++;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
