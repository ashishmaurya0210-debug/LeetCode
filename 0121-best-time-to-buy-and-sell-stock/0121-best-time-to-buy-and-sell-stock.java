class Solution {
    public int profit(int[] prices , int lowest , int index , int maxProfit) {
        if(index == prices.length-1) {
            return maxProfit = Math.max(maxProfit , prices[index] - lowest);
        }

        if(lowest > prices[index]) {
            lowest = prices[index];
        }

        maxProfit = Math.max(maxProfit , prices[index] - lowest);

        maxProfit = Math.max(maxProfit , profit(prices , lowest , index+1 , maxProfit));

        return maxProfit;
    }
    public int maxProfit(int[] prices) {
        if(prices.length == 1) {
            return 0;
        }
        
        return profit(prices , prices[0] , 1 , 0);
    }
}