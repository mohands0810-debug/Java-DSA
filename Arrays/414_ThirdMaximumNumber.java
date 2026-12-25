import java.util.Arrays;

/**
 * LeetCode 414. Third Maximum Number
 *
 * Link:       https://leetcode.com/problems/third-maximum-number/description/
 * Difficulty: Easy
 * Topic:      Arrays
 * Status:     Solved (35/35 testcases passed | 8 ms | 44.84 MB)
 *
 * Approach:
 *   Sort the array in ascending order, then scan backward from the maximum
 *   element while counting distinct values. Return the value when count
 *   reaches 3; otherwise return the overall maximum.
 *
 * Complexity:
 *   Time:  O(n log n) - dominated by Arrays.sort(nums)
 *   Space: O(log n) - recursion stack used by dual-pivot quicksort on int[]
 */
class Solution {
    public int thirdMax(int[] nums) {
        Arrays.sort(nums);

        int count = 1;
        int minNum = nums[nums.length - 1];

        for (int i = nums.length - 2; i >= 0; i--) {
            if (nums[i] < minNum) {
                minNum = nums[i];
                count++;
            }

            if (count == 3) {
                return minNum;
            }
        }

        return nums[nums.length - 1];
    }
}
