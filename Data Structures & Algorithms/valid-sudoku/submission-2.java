class Solution {
    public boolean isValidSudoku(char[][] board) {

        Set<Character> nums = new HashSet<>();
        for (int i = 0; i < board.length; i++){
            for (int j = 0; j < board[0].length; j++){
                if (board[i][j] == '.') {
                    continue;
                } else if (nums.contains(board[i][j])) {
                    return false;
                }
                else {
                    nums.add(board[i][j]);
                }
            }
            nums.clear();
        }

        for (int i = 0; i < board.length; i++){
            for (int j = 0; j < board[0].length; j++){
                if (board[j][i] == '.') {
                    continue;
                } else if (nums.contains(board[j][i])) {
                    return false;
                }
                else {
                    nums.add(board[j][i]);
                }
            }
            nums.clear();
        }

        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++){
                for (int u = 0; u < 3; u++){
                    for (int v = 0; v < 3; v++){
                        if (board[3 * i + u][3 * j + v] == '.') {
                            continue;
                        } else if (nums.contains(board[3 * i + u][3 * j + v])) {
                            return false;
                        }
                        else {
                            nums.add(board[3 * i + u][3 * j + v]);
                        }
                    }
                }
                nums.clear();
            }
        }

        return true;

    }
}
