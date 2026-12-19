package org.example;

import java.util.ArrayList;
import java.util.List;

public class Majority_Element_II {

//    https://leetcode.com/problems/majority-element-ii/description/
//    Given an integer array of size n, find all elements that appear more than ⌊n / 3⌋ times.
//
//    Example 1:
//    Input: nums = [3,2,3]
//    Output: [3]
//
//    Example 2:
//    Input: nums = [1]
//    Output: [1]
//
//    Example 3:
//    Input: nums = [1,2]
//    Output: [1,2]

    public static void main(String[] args) {

        int[] nums = new int[]{1, 2, 1, 2, 1, 3, 3, 2, 1, 5, 2};
        System.out.println(majorityElement(nums));

    }

//    Important observation
//    How many elements can appear more than n/3 times?
//    At most 2 elements.
//    Boyer-Moore Voting Algorithm (Optimized)
//    Remember the cancellation concept from Majority Element?
//    We can extend it!
//    Previously:- More than n/2 → One candidate.
//    Now:- More than n/3 → At most two candidates.
//    Therefore, we need two candidates and two counters.
// Time -> O(n) , Space -> O(1)
    public static  List<Integer> majorityElement(int[] nums) {

        List<Integer> result = new ArrayList<>();
        int candidate1 = 0 , candidate2 = 0 ;
        int count1 = 0 , count2 = 0 ;

        for(Integer n : nums){
            if(candidate1 == n){
                count1++;
            }else if(candidate2 == n){
                count2++;
            }else if(count1 == 0){
                candidate1 = n;
                count1 = 1;
            }else if(count2 == 0){
                candidate2 = n;
                count2 =1 ;
            }else{
                count1--;
                count2--;
            }
        }

        // Verifying actual elements
        count1 = 0;
        count2 = 0 ;

        for(Integer n : nums){
            if(n == candidate1) count1++;
            else if(n == candidate2) count2++;
        }

        int limit = nums.length / 3;

        if (count1 > limit) {
            result.add(candidate1);
        }

        if (count2 > limit) {
            result.add(candidate2);
        }


        return result;

    }

}
