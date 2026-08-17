import java.util.*;

class Solution {
    private int minCoin(int[] coins, int index, int amount, int[][] dp) {
        if(index == 0) {
            if(amount % coins[0] == 0) {
                return amount / coins[0];
            }
            return (int)1e9;
        }

        if(dp[index][amount] != -1) {
            return dp[index][amount];
        }

        int notPick = minCoin(coins, index - 1, amount, dp);

        int pick = (int)1e9;
        if(coins[index] <= amount) {
            pick = 1 + minCoin(coins, index, amount - coins[index], dp);
        }

        return dp[index][amount] = Math.min(pick, notPick);
    }

    public int coinChange(int[] coins, int amount) {
        int[][] dp = new int[coins.length][amount + 1];

        for(int i = 0; i < coins.length; i++) {
            Arrays.fill(dp[i], -1);
        }

        int ans = minCoin(coins, coins.length - 1, amount, dp);

        if(ans >= (int)1e9) {
            return -1;
        }

        return ans;
    }
}