class Solution {
    private int pathSum(int[][] grid , int m , int n , int[][] dp) {
        if(m == 0 && n == 0) {
            return grid[m][n];
        }

        if(m < 0 || n < 0) {
            return Integer.MAX_VALUE;
        }

        if(dp[m][n] != -1) {
            return dp[m][n];
        }

        int up = pathSum(grid , m-1 , n , dp);
        int left = pathSum(grid , m , n-1 , dp);

        return dp[m][n] = grid[m][n] + Math.min(up , left);
    }

    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];
        for(int i = 0 ; i < m ; i++) {
            Arrays.fill(dp[i] , -1);
        }
        return pathSum(grid , m-1 , n-1 , dp);
    }
}