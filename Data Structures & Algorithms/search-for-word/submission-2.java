class Solution {
    int[][] DIRECTIONS = new int[][]{{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
    boolean res = false;

    public boolean exist(char[][] board, String word) {
        for (int i = 0; i < board.length; i++){
            for (int j = 0; j < board[0].length; j++){
                dfs(board, word, i, j);
                if (res) return true;
            }
        }
        return false;
    }

    public void dfs(char[][] board, String word, int i, int j){
        if (word.charAt(0) != board[i][j]) return;
        if (word.length() == 1){
            res = true;
            return;
        }

        for (int[] d : DIRECTIONS){
            int x = i + d[0];
            int y = j + d[1];
            if (x >= 0 && y >= 0 && x < board.length && y < board[0].length){
                char saved = board[i][j];
                board[i][j] = '#';
                dfs(board, word.substring(1), x, y);
                board[i][j] = saved;
            }
        }
    }
}
