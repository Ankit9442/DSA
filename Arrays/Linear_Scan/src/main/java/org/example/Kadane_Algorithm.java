package org.example;

import java.util.Map;

public class Kadane_Algorithm {

//     https://leetcode.com/problems/maximum-subarray/description/
//     Given an integer array nums, find the subarray with the largest sum, and return its sum.
//    Example 1:
//    Input: nums = [-2,1,-3,4,-1,2,1,-5,4]
//    Output: 6
//    Explanation: The subarray [4,-1,2,1] has the largest sum 6.
//    Example 2:
//    Input: nums = [1]
//    Output: 1
//    Explanation: The subarray [1] has the largest sum 1.
//    Example 3:
//    Input: nums = [5,4,-1,7,8]
//    Output: 23
//    Explanation: The subarray [5,4,-1,7,8] has the largest sum 23.
    public static void main(String[] args) {

        int[] nums = {-2,1,-3,4,-1,2,1,-5,4};
        System.out.println(maxSubArray_Optimal(nums));

    }

    // Time -> O(n) , Space -> O(1)
    public static  int maxSubArray_Optimal(int[] nums) {
        int currentSum = 0 ;
        int MAX_SUM = Integer.MIN_VALUE;
        for (int num : nums) {
            currentSum += num;
            MAX_SUM = Math.max(currentSum, MAX_SUM);
            if (currentSum < 0)
                currentSum = 0;
        }
        return MAX_SUM;
    }

    // Time -> O(n^2) , Space -> O(1)
    public static  int maxSubArray_Better(int[] nums) {

        int currentSum = 0 ;
        int MAX_SUM = Integer.MIN_VALUE;
        for(int i = 0 ; i< nums.length; i++){
            currentSum = 0;
            for(int j = i ; j< nums.length; j++){
                currentSum += nums[j];
                MAX_SUM = Math.max(currentSum, MAX_SUM);
            }
        }
        return MAX_SUM;
    }

    // Time -> O(n^3) , Space -> O(1)
    public static  int maxSubArray_Brute_Force(int[] nums) {

        int MAX_SUM = Integer.MIN_VALUE;
        int currentSum = 0 ;
        for(int i = 0 ; i< nums.length; i++ ){
            for(int j = i ; j< nums.length; j++){
                currentSum = 0 ;
                for(int k = i ; k<= j ; k++){
                    currentSum += nums[k];
                }
                MAX_SUM = Math.max(currentSum, MAX_SUM);
            }
        }
        return MAX_SUM;
    }

}
