class Solution {
    private void dfs(char[][] grid , int row , int col) {
        if(row < 0 || col < 0 || row >= grid.length || col >= grid[0].length) {
            return;
        }

        if(grid[row][col] == 'X' || grid[row][col] == '#') {
            return;
        }

        // if(grid[row][col] != 'O') {
        //     return;
        // }

        grid[row][col] = '#';

        dfs(grid , row + 1 , col);
        dfs(grid , row - 1 , col);
        dfs(grid , row , col + 1);
        dfs(grid , row , col - 1);
    }

    public void solve(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        // row -> 0
        for(int col = 0 ; col < n ; col++) {
            if(grid[0][col] == 'O') {
                dfs(grid , 0 , col);
            }
        }

        // col -> 0
        for(int row = 0 ; row < m ; row++) {
            if(grid[row][0] == 'O') {
                dfs(grid , row , 0);
            }
        }

        // row -> m-1
        for(int col = 0 ; col < n ; col++) {
            if(grid[m-1][col] == 'O') {
                dfs(grid , m-1 , col);
            }
        }

        // col -> n-1
        for(int row = 0 ; row < m ; row++) {
            if(grid[row][n-1] == 'O') {
                dfs(grid , row , n-1);
            }
        }

        for(int row = 0 ; row < m ; row++) {
            for(int col = 0 ; col < n ; col++) {
                if(grid[row][col] == 'O') {
                    grid[row][col] = 'X';
                } else if(grid[row][col] == '#') {
                    grid[row][col] = 'O';
                }
            }
        }
    }
}