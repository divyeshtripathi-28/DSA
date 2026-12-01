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

    public void nQueens(char board[][], int row, List<List<String>> list) {
        if(row == board.length) {
            addToList(board, list);
        }

        for(int i = 0; i < board.length; i++) {
            if(isValid(board, row, i)) {
                board[row][i] = 'Q';
                nQueens(board, row + 1, list);
                board[row][i] = '.';
            }
        }
    }

    public void addToList(char board[][], List<List<String>> list) {
        List<String> arr = new ArrayList<>();
        for(int i = 0; i < board.length; i++) {
            StringBuilder sb = new StringBuilder();
            for(int j = 0; j < board.length; j++) {
                sb.append(board[i][j]);
            }
            arr.add(sb.toString());
        }

        list.add(arr);
    }
    public List<List<String>> solveNQueens(int n) {
        char board[][] = new char[n][n];

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                board[i][j] = '.';
            }
        }

        List<List<String>> list = new ArrayList<>();

        nQueens(board, 0, list);

        return list;
    }
}