class Solution {
    private int dfs(int[][] grid , int row , int col , boolean[][] visited) {
        if(row < 0 || col < 0 || row >= grid.length || col >= grid[0].length || grid[row][col] == 0 || visited[row][col] == true) {
            return 0;
        }

        visited[row][col] = true;
        int count = 0;

        count += dfs(grid , row + 1 , col , visited);
        count += dfs(grid , row - 1 , col , visited);
        count += dfs(grid , row , col + 1 , visited);
        count += dfs(grid , row , col - 1 , visited);

        return grid[row][col] + count;
    }
    public int findMaxFish(int[][] grid) {
        int max = Integer.MIN_VALUE;

        boolean[][] visited = new boolean[grid.length][grid[0].length];

        for(int row = 0 ; row < grid.length ; row++) {
            for(int col = 0 ; col < grid[0].length ; col++) {
                if(grid[row][col] != 0 && !visited[row][col]) {
                    max = Math.max(max , dfs(grid , row , col , visited));
                }
            }
        }

        if(max == Integer.MIN_VALUE) {
            return 0;
        }
        
        return max;
    }
}