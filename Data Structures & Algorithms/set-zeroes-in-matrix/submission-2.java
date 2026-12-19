class Solution {
    HashSet<Integer> xSet = new HashSet<>();
    HashSet<Integer> ySet = new HashSet<>();

    public void setZeroes(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++){
            for (int j = 0; j < matrix[0].length; j++){
                if (matrix[i][j] == 0) {
                    xSet.add(i);
                    ySet.add(j);
                }
            }
        }

        for (int x : xSet){
            for (int y = 0; y < matrix[0].length; y++){
                matrix[x][y] = 0;
            }
        }

        for (int y : ySet){
            for (int x = 0; x < matrix.length; x++){
                matrix[x][y] = 0;
            }
        }
    }
}
