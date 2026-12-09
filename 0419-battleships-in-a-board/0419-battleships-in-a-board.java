class Solution {
    private void bfs(char[][] board , int row , int col) {
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{row , col});
        board[row][col] = '.';

        int[] x = {1 , -1 , 0 , 0};
        int[] y = {0 , 0 , -1 , 1};

        while(!q.isEmpty()) {
            int[] cell = q.poll();

            int r = cell[0];
            int c = cell[1];

            for(int i = 0 ; i < 4 ; i++) {
                int nR = r + x[i];
                int nC = c + y[i];

                if(nR >= 0 && nC >= 0 && nR < board.length && nC < board[0].length && board[nR][nC] == 'X') {
                    q.offer(new int[]{nR , nC});
                    board[nR][nC] = '.';
                }
            }
        }
    }

    public int countBattleships(char[][] board) {

        int battleships = 0;
        
        for(int i = 0 ; i < board.length ; i++) {
            for(int j = 0 ; j < board[0].length ; j++) {
                if(board[i][j] == 'X') {
                    bfs(board , i , j);
                    battleships++;
                }
            }
        }

        return battleships;
    }
}