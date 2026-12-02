class Solution {
    class Node {
        int row;
        int col;
        int step;

        Node(int row , int col , int step) {
            this.row = row;
            this.col = col;
            this.step = step;
        }
    }

    public int[][] highestPeak(int[][] isWater) {
        int m = isWater.length;
        int n = isWater[0].length;

        Queue<Node> q = new LinkedList<>();

        int[][] height = new int[m][n];
        boolean[][] visited = new boolean[m][n];

        for(int i = 0 ; i < m ; i++) {
            for(int j = 0 ; j < n ; j++) {
                if(isWater[i][j] == 1) {
                    visited[i][j] = true;
                    q.offer(new Node(i , j , 0));
                } else {
                    visited[i][j] = false;
                }
            }
        }

        int[] x = {1 , -1 , 0 , 0};
        int[] y = {0 , 0 , 1 , -1};

        while(!q.isEmpty()) {
            Node cell = q.poll();
            int r = cell.row;
            int c = cell.col;
            int dis = cell.step;

            height[r][c] = dis;

            for(int i = 0 ; i < 4 ; i++) {
                int nR = r + x[i];
                int nC = c + y[i];

                // int neighbour = isWater[nR][nC];

                if(nR >= 0 && nC >= 0 && nR < m && nC < n && !visited[nR][nC]) {
                    q.offer(new Node(nR , nC , dis + 1));
                    visited[nR][nC] = true;
                }
            }
        }
        return height;
    }
}