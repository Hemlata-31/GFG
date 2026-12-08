class Solution {
    public int maxProfit(int[] prices) {
        // Code here
        int n = prices.length;
        int buy = prices[0];
        int maxprofit = 0;
        
        for(int i = 0; i < n; i++){
           int profit = prices[i] - buy;
           maxprofit = Math.max(maxprofit, profit);
           buy = Math.min(buy, prices[i]);
        }
        return maxprofit;
    }
}