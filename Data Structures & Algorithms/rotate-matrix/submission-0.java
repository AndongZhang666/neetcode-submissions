class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        int[][] temp = new int[n][n];
        for (int j = 0; j < n; j++){
            for (int i = 0; i < n; i++){
                temp[j][i] = matrix[n - 1 -i][j];
            }
        }

        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                matrix[i][j] = temp[i][j];
            }
        }
    }
}
