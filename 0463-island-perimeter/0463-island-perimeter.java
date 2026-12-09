class Solution {
    private int dfs(int[][] grid , int row , int col , boolean[][] visited) {
        if(row < 0 || col < 0 || row >= grid.length || col >= grid[0].length || grid[row][col] == 0) {
            return 1;
        }

        if(visited[row][col]) {
            return 0;
        }

        visited[row][col] = true;

        return dfs(grid , row + 1 , col , visited) + dfs(grid , row - 1 , col , visited) + dfs(grid , row , col + 1 , visited) + dfs(grid , row , col - 1 , visited); 
    }

    public int islandPerimeter(int[][] grid) {
        int perimeter = 0;

        boolean[][] visited = new boolean[grid.length][grid[0].length];

        for(int i = 0 ; i < grid.length ; i++) {
            for(int j = 0 ; j < grid[0].length ; j++) {
                if(grid[i][j] == 1 && !visited[i][j]) {
                    perimeter += dfs(grid , i , j , visited);
                }
            }
        }

        return perimeter;
    }
}