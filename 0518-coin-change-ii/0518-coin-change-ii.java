import java.util.*;

class Solution {
    private int ways(int[] coins , int index , int amount , int[][] dp) {
        if(index == 0) {
            if(amount % coins[index] == 0) {
                return 1;
            }
            return 0;
        }

        if(dp[index][amount] != -1) {
            return dp[index][amount];
        }

        int notPick = ways(coins , index-1 , amount , dp);

        int pick = 0;
        if(amount >= coins[index]) {
            pick = ways(coins , index , amount - coins[index] , dp);
        }

        return dp[index][amount] = pick + notPick;
    }

    public int change(int amount, int[] coins) {
        int[][] dp = new int[coins.length][amount+1];

        for(int i = 0 ; i < coins.length ; i++) {
            Arrays.fill(dp[i] , -1);
        }

        return ways(coins , coins.length-1 , amount , dp);
    }
}