class Solution {

    private int max(String[] strs , int i , int m , int n , int[][][] dp) {
        if(m < 0 || n < 0) {
            return Integer.MIN_VALUE;
        }

        if(i >= strs.length) {
            return 0;
        }

        if(dp[i][m][n] != -1) {
            return dp[i][m][n];
        }

        int mCopy = m;
        int nCopy = n;

        String s = strs[i];

        for(int k = 0 ; k < s.length() ; k++) {
            char ch = s.charAt(k);
            if(ch == '1') {
                n--;
            } else {
                m--;
            }
        }

        int pick = max(strs , i+1 , m , n , dp);

        if(pick != Integer.MIN_VALUE) {
            pick = 1 + pick;
        }

        int notPick = max(strs , i+1 , mCopy , nCopy , dp);

        return dp[i][mCopy][nCopy] = Math.max(pick , notPick);
    }

    public int findMaxForm(String[] strs, int m, int n) {

        int[][][] dp = new int[strs.length][m+1][n+1];

        for(int i = 0 ; i < strs.length ; i++) {
            for(int j = 0 ; j <= m ; j++) {
                Arrays.fill(dp[i][j] , -1);
            }
        }

        return max(strs , 0 , m , n , dp);
    }
}