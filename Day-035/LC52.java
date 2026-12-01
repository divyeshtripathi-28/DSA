class Solution {
    public boolean isValid(char board[][], int row, int col) {
        for(int i = 0; i < row; i++) {
            if(board[i][col] == 'Q') {
                return false;
            }
        }

        for(int i = row, j = col; i >= 0 && j >= 0; i--,j--) {
            if(board[i][j] == 'Q') {
                return false;
            }
        }

        for(int i = row, j = col; i >= 0 && j < board.length; i--,j++) {
            if(board[i][j] == 'Q') {
                return false;
            }
        }

        return true;
    }

    public void nQueens(char board[][], int row, int count[]) {
        if(row == board.length) {
            count[0]++;
        }

        for(int i = 0; i < board.length; i++) {
            if(isValid(board, row, i)) {
                board[row][i] = 'Q';
                nQueens(board, row + 1, count);
                board[row][i] = '.';
            }
        }
    }
    public int totalNQueens(int n) {
        char board[][] = new char[n][n];

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                board[i][j] = '.';
            }
        }

        int count[] = {0};

        nQueens(board, 0, count);

        return count[0];
    }
}