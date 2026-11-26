class Solution {
    private void dfs(char[][] board , int row , int col) {
        if(row < 0 || row >= board.length || col < 0 || col >= board[0].length) {
            return;
        }

        if(board[row][col] == '.') {
            return;
        }

        board[row][col] = '.';

        dfs(board , row - 1 , col);
        dfs(board , row + 1 , col);
        dfs(board , row , col + 1);
        dfs(board , row , col - 1);
    }

    public int countBattleships(char[][] board) {
        int battleship = 0;

        for(int row = 0 ; row < board.length ; row++) {
            for(int col = 0 ; col < board[0].length ; col++) {
                if(board[row][col] == 'X') {
                    dfs(board , row , col);
                    battleship++;
                }
            }
        }

        return battleship;
    }
}