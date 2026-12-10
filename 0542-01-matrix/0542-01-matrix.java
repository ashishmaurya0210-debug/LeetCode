class Solution {
    private void bfs(int[][] grid , int[][] distance) {
        Queue<int[]> q = new LinkedList<>();

        for(int i = 0 ; i < grid.length ; i++) {
            for(int j = 0 ; j < grid[0].length ; j++) {
                if(grid[i][j] == 0) {
                    q.offer(new int[]{i , j , 0});
                }
            }
        }

        int[] x = {1 , -1 , 0 , 0};
        int[] y = {0 , 0 , -1 , 1};

        while(!q.isEmpty()) {
            int[] cell = q.poll();

            int r = cell[0];
            int c = cell[1];
            int step = cell[2];

            distance[r][c] = step;

            for(int i = 0 ; i < 4 ; i++) {
                int nR = r + x[i];
                int nC = c + y[i];

                if(nR >= 0 && nC >= 0 && nR < grid.length && nC < grid[0].length && grid[nR][nC] == 1) {
                    q.offer(new int[]{nR , nC , step+1});
                    grid[nR][nC] = 0;
                }
            }
        }
    }

    public int[][] updateMatrix(int[][] grid) {
        int[][] distance = new int[grid.length][grid[0].length];

        bfs(grid , distance);

        return distance;
    }
}