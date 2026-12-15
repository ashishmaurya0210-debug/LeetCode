
class Solution {
    class Pair {
        int dis;
        int row;
        int col;
        
        Pair(int dis , int row , int col) {
            this.dis = dis;
            this.row = row;
            this.col = col;
        }
    }

    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;

        if(grid[0][0] == 1 || grid[n-1][n-1] == 1) {
            return -1;
        }

        Queue<Pair> q = new LinkedList<>();

        int[][] dis = new int[n][n];
        
        for(int i = 0 ; i < n ; i++) {
            Arrays.fill(dis[i] , Integer.MAX_VALUE);
        }
        
        dis[0][0] = 1;
        q.offer(new Pair(1 , 0 , 0));
        
        int[] x = {1 , -1 , 0 , 0 , -1 , 1 , 1 , -1};
        int[] y = {0 , 0 , 1 , -1 , 1 , 1 , -1 , -1};

        while(!q.isEmpty()) {
            Pair cell = q.poll();

            int row = cell.row;
            int col = cell.col;
            int distance = cell.dis;

            if(distance > dis[row][col]) {
                continue;
            }

            if(row == n-1 && col == n-1) {
                return distance;
            }

            for(int i = 0 ; i < 8 ; i++) {
                int newRow = row + x[i];
                int newCol = col + y[i];

                if(newRow >= 0 && newCol >= 0 && newRow < n && newCol < n && grid[newRow][newCol] == 0) {
                    if(dis[row][col] + 1 < dis[newRow][newCol]) {
                        dis[newRow][newCol] = dis[row][col] + 1;
                        q.offer(new Pair(dis[row][col] + 1 , newRow , newCol));
                    }
                }
            }
        }

        return -1;
    }
}
