class Solution {
    public int helper(int n, int mask, int[] dp) {
        int pos = Integer.bitCount(mask) + 1;

        if(pos == n + 1) {
            return 1;
        }

        if(dp[mask] != -1) {
            return dp[mask];
        }

        int count = 0;

        for(int i = 1; i <= n; i++) {

            if((mask & (1 << (i - 1))) == 0 && (i % pos == 0 || pos % i == 0)) {
                count += helper(n, mask | (1 << (i - 1)), dp);
            }
        }

        return dp[mask] = count;
    }

    public int countArrangement(int n) {

        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);

        return helper(n, 0, dp);
    }
}