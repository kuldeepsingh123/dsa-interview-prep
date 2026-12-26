package com.kuldeep.dsa.prefixsum;

import java.util.HashMap;
import java.util.Map;

/**
 * 560. Subarray Sum Equals K (Medium): https://leetcode.com/problems/subarray-sum-equals-k/
 *
 * Given an array of integers nums and an integer k, return the total number of subarrays whose
 * sum equals k. A subarray is a contiguous non-empty sequence of elements.
 *
 * Example 1: Input: nums = [1,1,1], k = 2  Output: 2
 * Example 2: Input: nums = [1,2,3], k = 3  Output: 2  Explanation: [1,2] and [3]
 *
 * Constraints: 1 <= nums.length <= 2 * 10^4; -1000 <= nums[i] <= 1000; -10^7 <= k <= 10^7
 *
 * Approach: Prefix sum + hash map. A subarray ending here sums to k exactly when some earlier
 * prefix equals prefix - k, so count how often each prefix has occurred. Seed {0: 1} so
 * subarrays starting at index 0 count. (Sliding window fails: values can be negative.)
 * Time: O(n)  Space: O(n)
 */
public final class SubarraySumEqualsK {

    private SubarraySumEqualsK() {
    }

    public static int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1); // the empty prefix, for subarrays that start at index 0
        int prefix = 0;
        int count = 0;
        for (int num : nums) {
            prefix += num;
            count += prefixCount.getOrDefault(prefix - k, 0);
            prefixCount.merge(prefix, 1, Integer::sum);
        }
        return count;
    }
}
