class Solution {
    int totalNQueens(int n) {
        boolean[][] board = new boolean[n][n];
        return NQueens(board, 0);
    }

    int NQueens(boolean[][] board, int r){
        if(r == board.length){
            return 1;
        }

        int count = 0;

        for(int c = 0; c < board[0].length; c++){
            if(isSafe(board, r, c)){
                board[r][c] = true;
                count += NQueens(board, r+1);
                board[r][c] =false;
            }
        }

        return count;
    }

    boolean isSafe(boolean[][] board, int r, int c) {
        for(int i = 0; i < r; i++){
            if(board[i][c]){
                return false;
            }
        }

        for (int i = 1; i <= Math.min(r, c); i++) {
            if(board[r-i][c-i]){
                return false;
            }
        }

        for (int i = 1; i <= Math.min(r, board[0].length-c-1); i++) {
            if(board[r-i][c+i]) {
                return false;
            }
        }

        return true;
    }
}