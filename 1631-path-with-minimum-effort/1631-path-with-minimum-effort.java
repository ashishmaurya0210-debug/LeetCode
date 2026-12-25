class Solution {
    class Pair {
        int effort;
        int row;
        int col;

        Pair(int effort , int row , int col) {
            this.effort = effort;
            this.row = row;
            this.col =col;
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

        pq.offer(new Pair(0 , 0 , 0));
        effort[0][0] = 0;

        int[] x = {1 , -1 , 0 , 0};
        int[] y = {0 , 0 , 1 , -1};

        while(!pq.isEmpty()) {
            Pair cell = pq.poll();

            int currEffort = cell.effort;
            int row = cell.row;
            int col = cell.col;

            if(row == m-1 && col == n-1) {
                return currEffort;
            }

            if(currEffort > effort[row][col]) {
                continue;
            }

            for(int i = 0 ; i < 4 ; i++) {
                int newRow = row + x[i];
                int newCol = col + y[i];

                if(newRow >= 0 && newCol >= 0 && newRow < m && newCol < n) {
                    int pathDiff = Math.abs(heights[newRow][newCol] - heights[row][col]);

                    int newEffort = Math.max(currEffort , pathDiff);

                    if(newEffort < effort[newRow][newCol]) {
                        effort[newRow][newCol] = newEffort;
                        pq.offer(new Pair(newEffort , newRow , newCol));
                    }
                }
            }
        }
        return 0;
    }
}