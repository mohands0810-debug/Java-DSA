/**
 * LeetCode 1672. Richest Customer Wealth
 *
 * Link:       https://leetcode.com/problems/richest-customer-wealth/description/
 * Difficulty: Easy
 * Topic:      Arrays (Matrix / Row Sum)
 * Status:     Solved (36/36 testcases passed | 0 ms | 44.34 MB)
 *
 * Approach:
 *   Iterate through each customer's bank accounts, compute the row sum,
 *   and track the maximum wealth encountered.
 *
 * Complexity:
 *   Time:  O(m * n) - where m is the number of customers and n is the number of banks
 *   Space: O(1) - constant auxiliary space for tracking current and maximum wealth
 */
class Solution {
    public int maximumWealth(int[][] accounts) {
        int res = 0;
        for (int i = 0; i < accounts.length; i++) {
            int temp = 0;
            for (int j = 0; j < accounts[i].length; j++) {
                temp += accounts[i][j];
            }
            res = Math.max(res, temp);
        }
        return res;
    }
}
