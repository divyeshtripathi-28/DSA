class Solution {
    public boolean check(char[][] board, String word, int idx, int i, int j, boolean incl[][]) {
        if(word.length() - 1 == idx) {
            return true;
        }

        incl[i][j] = true;
        idx++;

        if(i < board.length - 1 && !incl[i + 1][j] && word.charAt(idx) == board[i + 1][j]) {
            if(check(board, word, idx, i + 1, j, incl)) {
                return true;
            }
        }

        if(j < board[0].length - 1 && !incl[i][j + 1] && word.charAt(idx) == board[i][j + 1]) {
            if(check(board, word, idx, i, j + 1, incl)) {
                return true;
            }
        }

        if(i > 0 && !incl[i - 1][j] && word.charAt(idx) == board[i - 1][j]) {
            if(check(board, word, idx, i - 1, j, incl)) {
                return true;
            }
        }

        if(j > 0 && !incl[i][j - 1] && word.charAt(idx) == board[i][j - 1]) {
            if(check(board, word, idx, i, j - 1, incl)) {
                return true;
            }
        }

        incl[i][j] = false;

        return false;
    }
    public boolean exist(char[][] board, String word) {
        for(int i = 0; i < board.length; i++) {
            for(int j = 0; j < board[0].length; j++) {
                if(board[i][j] == word.charAt(0)) {
                    if(check(board, word, 0, i, j, new boolean[board.length][board[0].length])) {
                        return true;
                    }
                }
            }
        }

        return false;
    }
}