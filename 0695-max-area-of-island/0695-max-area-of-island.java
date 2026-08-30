class Solution {
    private int dfs(int[][] grid , int row , int col) {
        if(row < 0 || col < 0 || row >= grid.length || col >= grid[0].length || grid[row][col] == 0) {
            return 0;
        }

        int area = 0;

        grid[row][col] = 0;

        area += dfs(grid , row + 1 , col);
        area += dfs(grid , row - 1 , col);
        area += dfs(grid , row , col + 1);
        area += dfs(grid , row , col - 1);

        return 1 + area;  
    }

    public int maxAreaOfIsland(int[][] grid) {
        int area = 0;

        for(int row = 0 ; row < grid.length ; row++) {
            for(int col = 0 ; col < grid[0].length ; col++) {
                if(grid[row][col] == 1) {
                    area = Math.max(area , dfs(grid , row , col));
                }
            }
        }
        return area;
    }
}