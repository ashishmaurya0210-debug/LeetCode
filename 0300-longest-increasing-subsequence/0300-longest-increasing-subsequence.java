class Solution {
    private int helper(int[] nums, int n, int i, int prev, int[][] dp) {

        if(i == n) {
            return 0;
        }

        if(dp[i][prev + 1] != -1) {
            return dp[i][prev + 1];
        }

        if(prev == -1 || nums[i] > nums[prev]) {

            int c1 = 1 + helper(nums, n, i + 1, i, dp);
            int c2 = helper(nums, n, i + 1, prev, dp);

            return dp[i][prev + 1] = Math.max(c1, c2);
        }

        return dp[i][prev + 1] = helper(nums, n, i + 1, prev, dp);
    }

    public int lengthOfLIS(int[] nums) {

        int n = nums.length;

        int[][] dp = new int[n][n + 1];
        for(int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }
        return helper(nums, n, 0, -1, dp);
    }
}