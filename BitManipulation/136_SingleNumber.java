/**
 * LeetCode 136. Single Number
 *
 * Link:       https://leetcode.com/problems/single-number/description/
 * Difficulty: Easy
 * Topic:      BitManipulation
 * Status:     Solved (61/61 testcases passed | 1 ms | 46.25 MB)
 *
 * Approach:
 *   XOR all elements in nums together. Because x ^ x == 0 and x ^ 0 == x
 *   (and XOR is commutative and associative), every duplicate pair cancels out,
 *   leaving only the single element that appears once.
 *
 * Complexity:
 *   Time:  O(n) - single pass through nums
 *   Space: O(1) - constant auxiliary space for res
 */
class Solution {
    public int singleNumber(int[] nums) {
        int res = 0;

        for (int n : nums) {
            res ^= n;
        }
        return res;
    }
}
