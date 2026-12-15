class Solution {
    class Pair {
        int effort;
        int row;
        int col;

        Pair(int effort , int row , int col) {
            this.effort = effort;
            this.row = row;
            this.col = col;
        }
    }

    public int minimumEffortPath(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a , b) -> a.effort - b.effort
        );

        int[][] effort = new int[m][n];
        for(int i = 0 ; i < m ; i++) {
            Arrays.fill(effort[i] , Integer.MAX_VALUE);
        }

        effort[0][0] = 0;
        pq.offer(new Pair(0 , 0 , 0));

        int[] x = {1 , -1 , 0 , 0};
        int[] y = {0 , 0 , 1 , -1};

        while(!pq.isEmpty()) {
            Pair cell = pq.poll();

            int currentEffort = cell.effort;
            int row = cell.row;
            int col = cell.col;

            if(row == m-1 && col == n-1) {
                return currentEffort;
            }

            if(currentEffort > effort[row][col]) {
                continue;
            }

            for(int i = 0 ; i < 4 ; i++) {
                int newRow = row + x[i];
                int newCol = col + y[i];

                if(newRow >= 0 && newCol >= 0 && newRow < m && newCol < n) {
                    int difference = Math.abs(heights[row][col] - heights[newRow][newCol]);

                    int newEffort = Math.max(currentEffort , difference);

                    if(newEffort < effort[newRow][newCol]) {
                        effort[newRow][newCol] = newEffort;
                        pq.offer(new Pair(newEffort, newRow, newCol));
                    }
                }
            }
        }

        return 0;
    }
}