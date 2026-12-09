class Solution {
    private void dfs(char[][] board , int row , int col) {
        if(row < 0 || col < 0 || row >= board.length || col >= board[0].length) {
            return;
        }

        if(board[row][col] != 'O') {
            return;
        }

        board[row][col] = '#';

        dfs(board , row + 1 , col);
        dfs(board , row - 1 , col);
        dfs(board , row , col + 1);
        dfs(board , row , col - 1);
    }

    public void solve(char[][] board) {
        
        //row = 0
        for(int col = 0 ; col < board[0].length ; col++) {
            if(board[0][col] == 'O') {
                dfs(board , 0 , col);
            }
        }

        //row = m-1
        for(int col = 0 ; col < board[0].length ; col++) {
            if(board[board.length-1][col] == 'O') {
                dfs(board , board.length-1 , col);
            }
        }

        //col = 0
        for(int row = 0 ; row < board.length ; row++) {
            if(board[row][0] == 'O') {
                dfs(board , row , 0);
            }
        }

        //col = n-1
        for(int row = 0 ; row < board.length ; row++) {
            if(board[row][board[0].length-1] == 'O') {
                dfs(board , row , board[0].length-1);
            }
        }

        for(int i = 0 ; i < board.length ; i++) {
            for(int j = 0 ; j < board[0].length ; j++) {
                if(board[i][j] == 'O') {
                    board[i][j] = 'X';
                } else if(board[i][j] == '#') {
                    board[i][j] = 'O';
                }
            }
        }
    }
}