/**
 * LeetCode 121. Best Time to Buy and Sell Stock
 *
 * Link:       https://leetcode.com/problems/best-time-to-buy-and-sell-stock/description/
 * Difficulty: Easy
 * Topic:      Arrays (Greedy)
 * Status:     Solved (213/213 testcases passed | 2 ms | 93.77 MB)
 *
 * Approach:
 *   Track the lowest buying price seen so far while scanning prices from left
 *   to right. At each day, update buyPrice if a lower price is found and update
 *   the maximum profit with (prices[i] - buyPrice).
 *
 * Complexity:
 *   Time:  O(n) - single pass through prices
 *   Space: O(1) - constant auxiliary space for buyPrice and profit
 */
class Solution {
    public int maxProfit(int[] prices) {
        int buyPrice = prices[0];
        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (buyPrice > prices[i]) {
                buyPrice = prices[i];
            }
            profit = Math.max(profit, prices[i] - buyPrice);
        }
        return profit;
    }
}
