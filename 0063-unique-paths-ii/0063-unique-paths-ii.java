class Solution {
    private int helper(int[][] grid , int m , int n , int[][] dp) {
        if(m == 0 && n == 0) {
            return 1;
        }

        if(m < 0 || n < 0) {
            return 0;
        }

        if(dp[m][n] != -1) {
            return dp[m][n];
        }

        if(grid[m][n] == 1) {
            return 0;
        }

        int up = helper(grid , m-1 , n , dp);
        int left = helper(grid , m , n-1 , dp);

        return dp[m][n] = up + left;
    }

    public int uniquePathsWithObstacles(int[][] grid) {

        if(grid[0][0] == 1) {
            return 0;
        }
        
        int[][] dp = new int[grid.length][grid[0].length];
        
        for(int i = 0 ; i < grid.length ; i++) {
            Arrays.fill(dp[i] , -1);
        }
        return helper(grid , grid.length-1 , grid[0].length-1 , dp);
    }
}