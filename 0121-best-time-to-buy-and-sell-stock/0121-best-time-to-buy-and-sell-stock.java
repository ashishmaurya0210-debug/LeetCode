class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int lowet = prices[0];

        for(int i = 1 ; i < prices.length ; i++) {
            if(lowet > prices[i]) {
                lowet = prices[i];
            }

            maxProfit = Math.max(maxProfit , prices[i] - lowet);
        }
        return maxProfit;
    }
}