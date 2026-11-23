
class Solution {
    private void bfs(char[][] grid, int row, int col, boolean[][] visited) {
        Queue<int[]> q = new LinkedList<>();

        q.add(new int[]{row, col});
        visited[row][col] = true;

        int[] delRow = {-1, 1, 0, 0};
        int[] delCol = {0, 0, -1, 1};

        while(!q.isEmpty()) {
            int[] point = q.poll();

            int r = point[0];
            int c = point[1];

            for(int i = 0; i < 4; i++) {
                int newRow = r + delRow[i];
                int newCol = c + delCol[i];

                if(newRow >= 0 && newRow < grid.length &&
                   newCol >= 0 && newCol < grid[0].length &&
                   grid[newRow][newCol] == '1' &&
                   !visited[newRow][newCol]) {

                    visited[newRow][newCol] = true;
                    q.offer(new int[]{newRow, newCol});
                }
            }
        }
    }

    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        boolean[][] visited = new boolean[m][n];

        int isLand = 0;

        for(int row = 0; row < m; row++) {
            for(int col = 0; col < n; col++) {

                if(grid[row][col] == '1' && !visited[row][col]) {
                    isLand++;
                    bfs(grid, row, col, visited);
                }
            }
        }

        return isLand;
    }
}


