class Solution {
    private boolean dfs(int[][] grid , int row , int col) {
        if(row < 0 || col < 0 || row >= grid.length || col >= grid[0].length) {
            return false;
        }

        if(grid[row][col] == 1) {
            return true;
        }

        if(row == 0 || col == 0 || row == grid.length-1 || col == grid[0].length-1) {
            return false;
        }

        grid[row][col] = 1;

        boolean up = dfs(grid , row - 1 , col);
        boolean down = dfs(grid , row + 1 , col);
        boolean right = dfs(grid , row , col + 1);
        boolean left = dfs(grid , row , col - 1);

        return up && down && right && left;
    }

    public int closedIsland(int[][] grid) {
        int isLand = 0;

        for(int row = 1 ; row < grid.length-1 ; row++) {
            for(int col = 1 ; col < grid[0].length-1 ; col++) {
                if(grid[row][col] == 0) {
                    if(dfs(grid , row , col)) {
                        isLand++;
                    }
                }
            }
        }

        return isLand;
    }
}

// class Solution {
//     private boolean dfs(int[][] grid , int row , int col) {
//         if(row <= 0 || col <= 0 || row >= grid.length-1 || col >= grid[0].length-1) {
//             return false;
//         }

//         if(grid[row][col] == 1) {
//             return true;
//         }

//         grid[row][col] = 1;

//         boolean up = dfs(grid , row - 1 , col);
//         boolean down = dfs(grid , row + 1 , col);
//         boolean right = dfs(grid , row , col + 1);
//         boolean left = dfs(grid , row , col - 1);

//         return up && down && right && left;

//         // return dfs(grid , row + 1 , col) &&
//         // dfs(grid , row - 1 , col) &&
//         // dfs(grid , row , col + 1) &&
//         // dfs(grid , row , col - 1);
//     }
//     public int closedIsland(int[][] grid) {
//         int isLand = 0;

//         for(int row = 1 ; row < grid.length-1 ; row++) {
//             for(int col = 1 ; col < grid[0].length-1 ; col++) {
//                 if(grid[row][col] == 0) {
//                     if(dfs(grid , row , col)) {
//                         isLand++;
//                     }
//                 }
//             }
//         }

//         return isLand;
//     }
// }