// Problem: 1480. Running Sum of 1d Array
// Link: https://leetcode.com/problems/running-sum-of-1d-array/description/
// Difficulty: Easy
// Topic: Arrays (Prefix Sum)
// Status: Solved (54/54 testcases passed, 0 ms, 43.84 MB)
// Time Complexity: O(n) - single pass through the array
// Auxiliary Space Complexity: O(1) - in-place prefix sum
// Date: 2026-12-02

class Solution {
    public int[] runningSum(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            nums[i] = nums[i - 1] + nums[i];
        }
        return nums;
    }
}
