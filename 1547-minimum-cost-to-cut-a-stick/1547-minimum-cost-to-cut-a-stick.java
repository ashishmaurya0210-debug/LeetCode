class Solution {
    private int helper(int[] cuts, int i, int j, int[][] dp) {
        if(i > j) {
            return 0;
        }

        if(dp[i][j] != -1) {
            return dp[i][j];
        }

        int min = Integer.MAX_VALUE;

        for(int k = i; k <= j; k++) {
            int cost = cuts[j + 1] - cuts[i - 1] + helper(cuts, i, k - 1, dp) + helper(cuts, k + 1, j, dp);
            min = Math.min(min, cost);
        }

        return dp[i][j] = min;
    }

    public int minCost(int n, int[] cuts) {
        int[] arr = new int[cuts.length + 2];
        arr[0] = 0;
        arr[arr.length - 1] = n;

        for(int i = 0; i < cuts.length; i++) {
            arr[i + 1] = cuts[i];
        }

        Arrays.sort(arr);

        int[][] dp = new int[arr.length][arr.length];

        for(int i = 0; i < arr.length; i++) {
            Arrays.fill(dp[i], -1);
        }

        return helper(arr, 1, arr.length - 2, dp);
    }
}