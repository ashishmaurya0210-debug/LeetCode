class Solution {
    public int profit(int[] prices , int lowest , int index , int maxProfit , int[] dp) {
        if(index == prices.length-1) {
            return maxProfit = Math.max(maxProfit , prices[index] - lowest);
        }

        if(lowest > prices[index]) {
            lowest = prices[index];
        }

        if(dp[index] != -1) {
            return dp[index];
        }

        maxProfit = Math.max(maxProfit , prices[index] - lowest);

        maxProfit = Math.max(maxProfit , profit(prices , lowest , index+1 , maxProfit , dp));

        return dp[index] = maxProfit;
    }
    public int maxProfit(int[] prices) {
        if(prices.length == 1) {
            return 0;
        }
        
        int[] dp = new int[prices.length+1];
        Arrays.fill(dp , -1);

        return profit(prices , prices[0] , 1 , 0 , dp);
    }
}