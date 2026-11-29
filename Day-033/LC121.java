class Solution {
    public int maxProfit(int[] prices) {
        int k = 0;
        int profit = 0;
        for(int i = 1; i < prices.length; i++) {
            if(prices[i] - prices[k] > profit) {
                profit = prices[i] - prices[k];
            }
            if(prices[k] > prices[i]) {
                k = i;
            }
        }
        return profit;
    }
}