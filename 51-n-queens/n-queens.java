class Solution {
    List<List<String>> solveNQueens(int n) {
        boolean[][] board = new boolean[n][n];
        return NQueens(board, 0, new ArrayList<>());
    }

    List<List<String>> NQueens(boolean[][] board, int r, List<List<String>> list){
        if(r == board.length){
             list.add(display(board));
        }


        for(int c = 0; c < board[0].length; c++){
            if(isSafe(board, r, c)){
                board[r][c] = true;
                NQueens(board, r+1, list);
                board[r][c] =false;
            }
        }

        return list;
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

    List<String> display(boolean[][] board) {
        List<String> list = new ArrayList<>();

        for(boolean[] row : board){
            String s = "";
            for(boolean element : row){
                if(element){
                    s += 'Q';
                } else{
                    s += '.';
                }
            }
            list.add(s);
        }
        return list;
    }
}