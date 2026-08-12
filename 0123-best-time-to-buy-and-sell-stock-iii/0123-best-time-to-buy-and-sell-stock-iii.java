class Solution {
    private int profit(int[] prices , int i , int k , int[][] dp) {
        if(i == prices.length) {
            return 0;
        }

        if(k == 0) {
            return 0;
        }

        if(dp[i][k] != -1) {
            return dp[i][k];
        }

        if(k % 2 == 0) {
            int buy1 = profit(prices , i+1 , k-1 , dp) - prices[i];
            int skip1 = profit(prices , i+1 , k , dp);
            return dp[i][k] = Math.max(buy1 , skip1);
        } else {
            int sell1 = profit(prices , i+1 , k-1 , dp) + prices[i];
            int skip2 = profit(prices , i+1 , k , dp);
            return dp[i][k] = Math.max(sell1 , skip2);
        }
    }
    public int maxProfit(int[] prices) {
        int k = 4;
        int[][] dp = new int[prices.length][k+1];
        for(int i = 0 ; i < prices.length ; i++) {
            Arrays.fill(dp[i] , -1);
        }
        return profit(prices , 0 , k , dp);
    }
}