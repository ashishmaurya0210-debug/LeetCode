class Solution {
    private void dfs(int[][] grid , int row , int col) {
        if(row < 0 || col < 0 || row >= grid.length || col >= grid[0].length) {
            return;
        }
        
        if(grid[row][col] != 1) {
            return;
        }
        
        grid[row][col] = 0;
        
        dfs(grid , row + 1 , col);
        dfs(grid , row - 1 , col);
        dfs(grid , row , col + 1);
        dfs(grid , row , col - 1);
    }

    public int numEnclaves(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        
        for(int col = 0 ; col < m ; col++) {
            if(grid[0][col] == 1) {
                dfs(grid , 0 , col);
            }
        }
        
        for(int row = 0 ; row < n ; row++) {
            if(grid[row][0] == 1) {
                dfs(grid , row , 0);
            }
        }
        
        for(int col = 0 ; col < m ; col++) {
            if(grid[n-1][col] == 1) {
                dfs(grid , n-1 , col);
            }
        }
        
        for(int row = 0 ; row < n ; row++) {
            if(grid[row][m-1] == 1) {
                dfs(grid , row , m-1);
            }
        }
        
        int cell = 0;

        for(int i = 0 ; i < n ; i++) {
            for(int j = 0 ; j < m ; j++) {
                if(grid[i][j] == 1) {
                    cell++;
                } 
            }
        }
        return cell;
    }
}