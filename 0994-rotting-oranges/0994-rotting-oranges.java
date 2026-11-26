class Solution {
    private int bfs(int[][] grid , int fresh) {
        Queue<int[]> q = new LinkedList<>();

        for(int row = 0 ; row < grid.length ; row++) {
            for(int col = 0 ; col < grid[0].length ; col++) {
                if(grid[row][col] == 2) {
                    q.offer(new int[]{row , col});
                }
            }
        }

        int time = 0;

        int[] row = {1 , 0 , -1 , 0};
        int[] col = {0 , 1 , 0 , -1};

        while(!q.isEmpty() && fresh != 0) {

            int size = q.size();

            for(int i = 0 ; i < size ; i++) {

                int[] rotten = q.poll();

                int r= rotten[0];
                int c = rotten[1];

                for(int j = 0 ; j < 4 ; j++) {
                    int newRow = r + row[j];
                    int newCol = c + col[j];

                    if(newRow >= 0 && newRow < grid.length && newCol >= 0 && 
                    newCol < grid[0].length && grid[newRow][newCol] == 1) {
                        q.offer(new int[]{newRow , newCol});
                        grid[newRow][newCol] = 2;
                        fresh--;
                    }
                }
            }

            time++;
        }

        if(fresh != 0) {
            return -1;
        }

        return time;
    }

    public int orangesRotting(int[][] grid) {
        int fresh = 0;

        for(int row = 0 ; row < grid.length ; row++) {
            for(int col = 0 ; col < grid[0].length ; col++) {
                if(grid[row][col] == 1) {
                    fresh++;
                }
            }
        }

        int time = bfs(grid , fresh);

        return time;
    }
}