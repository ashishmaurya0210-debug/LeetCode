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

    public int[][] updateMatrix(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] distance = new int[m][n];

        boolean[][] visited = new boolean[m][n];

        Queue<Node> q = new LinkedList<>();

        for(int i = 0 ; i < m ; i++) {
            for(int j = 0 ; j < n ; j++) {
                if(grid[i][j] == 0) {
                    q.add(new Node(i , j , 0));
                    visited[i][j] = true;
                } else {
                    visited[i][j] = false;
                }
            }
        }

        int[] x = {1 , -1 , 0 , 0};
        int[] y = {0 , 0 , -1 , 1};

        while(!q.isEmpty()) {
            Node node = q.poll();

            int r = node.row;
            int c = node.col;
            int s = node.step;

            distance[r][c] = s;

            for(int i = 0 ; i < 4 ; i++) {
                int nR = r + x[i];
                int nC = c + y[i];

                if(nR >= 0 && nC >= 0 && nR < m && nC < n && !visited[nR][nC]) {
                    visited[nR][nC] = true;
                    q.add(new Node(nR , nC , s+1));
                }
            }
        }
        return distance;
    }
}