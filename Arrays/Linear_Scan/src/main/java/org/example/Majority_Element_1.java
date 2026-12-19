package org.example;

import java.util.HashMap;
import java.util.Map;

public class Majority_Element_1 {

//    https://leetcode.com/problems/majority-element/description/
//    Given an array nums of size n, return the majority element.
//    The majority element is the element that appears more than ⌊n / 2⌋ times. You may assume that the majority element always exists in the array.
//
//    Example 1:
//    Input: nums = [3,2,3]
//    Output: 3

//    Example 2:
//    Input: nums = [2,2,1,1,1,2,2]
//    Output: 2
    public static void main(String[] args) {

        int[] nums = {2,2,1,1,1,2,2};
        int[] nums2 = {3,2,3};
        System.out.println( majorityElement_Optimal_Approach(nums2));

    }

    // Time -> O(n) , Space -> O(1)
    // Boyer Moore Voting Algorithm
    // Core intuition - majority element appear more than n/2 time , Even if every non-majority element cancel one majority element , it remains
    public static int majorityElement_Optimal_Approach(int[] nums) {
        int count = 0 ;
        int value = nums[0];
        for (int num : nums) {
            if (count == 0) {
                value = num;
                count = 1;
            } else if (value == num) {
                count++;
            } else {
                count--;
            }
        }
        return value ;
    }

    // Time -> O(n) , Space -> O(n)
    public static int majorityElement_Better(int[] nums) {

        Map<Integer , Integer > map = new HashMap<>();
        for( Integer i : nums ){
            map.put(i , map.getOrDefault(i , 0 ) +1 );
        }

        for(Map.Entry<Integer , Integer> entry : map.entrySet()){
            if(entry.getValue() > nums.length/2)
                return entry.getKey();
        }
        return -1;
    }

    // Time -> O(n^2) , Space -> O(1)
    public static int majorityElement_BruteForce(int[] nums) {

        int n = nums.length;
        int count = 0;
        for (int j : nums) {
            for (int num : nums) {
                if (j == num) {
                    count++;
                }
            }
            if (count > n / 2) {
                return j;
            } else {
                count = 0;
            }
        }
        return -1;
    }



}

