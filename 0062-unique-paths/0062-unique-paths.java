class Solution {
    private int helper(int i , int j , int m , int n , int[][] dp) {
        if(i == m-1 && j == n-1) {
            return 1;
        }

        if(i >= m || j >= n) {
            return 0;
        }

        if(dp[i][j] != -1) {
            return dp[i][j];
        }

        int right = helper(i , j+1 , m , n , dp);
        int down = helper(i+1 , j , m , n , dp);

        return dp[i][j] = right + down;
    }
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m+1][n+1];
        for(int i = 0 ; i < m ; i++) {
            Arrays.fill(dp[i] , -1);
        }
        return helper(0 , 0 , m , n , dp);
    }
}

// class Solution {
//     private int helper(int m , int n , int[][] dp) {
//         if(m == 0 && n == 0) {
//             return 1;
//         }

//         if(m < 0 || n < 0) {
//             return 0;
//         }

//         if(dp[m][n] != -1) {
//             return dp[m][n];
//         }

//         int left = helper(m , n-1 , dp);
//         int up = helper(m-1 , n , dp);

//         return dp[m][n] = left + up;
//     }
//     public int uniquePaths(int m, int n) {
//         int[][] dp = new int[m+1][n+1];
//         for(int i = 0 ; i < m ; i++) {
//             Arrays.fill(dp[i] , -1);
//         }
//         return helper(m-1 , n-1 , dp);
//     }
// }

// class Solution {
//     private int helper(int m , int n) {
//         if(m == 0 && n == 0) {
//             return 1;
//         }

//         if(m < 0 || n < 0) {
//             return 0;
//         }

//         int left = helper(m , n-1);
//         int up = helper(m-1 , n);

//         return left + up;
//     }
//     public int uniquePaths(int m, int n) {
//         return helper(m-1 , n-1);
//     }
// }