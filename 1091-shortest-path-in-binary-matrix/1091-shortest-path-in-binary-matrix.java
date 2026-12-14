class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;

        if(grid[0][0] == 1 || grid[n-1][n-1] == 1) {
            return -1;
        }

        Queue<int[]> q = new LinkedList<>();
        boolean[][] visited = new boolean[n][n];

        int[][] directions = {
            {-1, -1}, {-1, 0}, {-1, 1},
            {0, -1},           {0, 1},
            {1, -1},  {1, 0},  {1, 1}
        };

        q.offer(new int[]{0, 0, 1});
        visited[0][0] = true;

        while(!q.isEmpty()) {
            int[] curr = q.poll();

            int row = curr[0];
            int col = curr[1];
            int distance = curr[2];

            if(row == n-1 && col == n-1) {
                return distance;
            }

            for(int[] dir : directions) {
                int newRow = row + dir[0];
                int newCol = col + dir[1];

                if(newRow >= 0 && newCol >= 0 &&
                   newRow < n && newCol < n &&
                   grid[newRow][newCol] == 0 &&
                   !visited[newRow][newCol]) {

                    visited[newRow][newCol] = true;

                    q.offer(new int[]{
                        newRow, newCol, distance + 1
                    });
                }
            }
        }

        return -1;
    }
}