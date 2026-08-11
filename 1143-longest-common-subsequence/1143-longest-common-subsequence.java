class Solution {
    private int helper(String text1, String text2, int i, int j, int[][] dp) {
        if(i < 0 || j < 0) {
            return 0;
        }

        if(dp[i][j] != -1) {
            return dp[i][j];
        }

        if(text1.charAt(i) == text2.charAt(j)) {
            return dp[i][j] = 1 + helper(text1, text2, i - 1, j - 1, dp);
        }

        int c1 = helper(text1, text2, i - 1, j, dp);
        int c2 = helper(text1, text2, i, j - 1, dp);

        return dp[i][j] = Math.max(c1, c2);
    }

    public int longestCommonSubsequence(String text1, String text2) {
        int n = text1.length();
        int m = text2.length();

        int[][] dp = new int[n][m];

        for(int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }

        return helper(text1, text2, n - 1, m - 1, dp);
    }
}