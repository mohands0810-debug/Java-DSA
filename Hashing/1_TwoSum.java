import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 1. Two Sum
 *
 * Link:       https://leetcode.com/problems/two-sum/
 * Difficulty: Easy
 * Topic:      Hashing
 * Status:     Solved (66/66 testcases passed | 2 ms | 46.72 MB)
 *
 * Approach:
 *   Use a one-pass HashMap mapping each value to its index. For each element
 *   nums[i], check whether (target - nums[i]) already exists in the map; if so,
 *   return the pair of indices immediately.
 *
 * Complexity:
 *   Time:  O(n) average - single pass with O(1) average HashMap lookup/insertion
 *   Space: O(n) - stores up to n elements in the HashMap
 */
class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> numMap = new HashMap<>();
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            int complement = target - nums[i];
            if (numMap.containsKey(complement)) {
                return new int[] {numMap.get(complement), i};
            }
            numMap.put(nums[i], i);
        }
        return new int[] {}; // No solution found
    }
}
