package com.kuldeep.dsa.slidingwindow;

/**
 * Classic: Maximum Sum Subarray of Size K (Easy; fixed-size sliding window)
 *
 * Given an integer array nums and an integer k, return the largest sum of any contiguous
 * subarray of exactly k elements.
 *
 * Example 1: Input: nums = [2,1,5,1,3,2], k = 3  Output: 9  Explanation: [5,1,3]
 * Example 2: Input: nums = [2,3,4,1,5], k = 2  Output: 7  Explanation: [3,4]
 * Example 3: Input: nums = [-1,-2,-3], k = 2  Output: -3  Explanation: [-1,-2]
 *
 * Constraints: 1 <= k <= nums.length <= 10^5; -10^4 <= nums[i] <= 10^4
 */
public final class MaxSumSubarrayOfSizeK {

    private MaxSumSubarrayOfSizeK() {
    }

    public static void main(String[] args){
        int[] nums = {2,1,5,1,3,2};
        int k = 3;
        System.out.println("Output = "+ maxSum(nums, k));
    }

    public static int maxSum(int[] nums, int k) {

        int maxSum = 0;
        for(int i = 0; i < k; i++){
            maxSum += nums[i];
        }
        System.out.println("Max Sum = "+ maxSum + " k = "+ k);
        int j=0;
        int temp = maxSum;
        for(int i = k; i< nums.length; i++){
           temp = temp - nums[j++] + nums[i];
           System.out.println("maxSum = "+ maxSum + " nums[j++] = "+ nums[j-1]+ " nums[k] = "+ nums[i]);
           if(temp > maxSum){
               maxSum = temp;
           }
        }
        return maxSum;
    }
}
