class NumMatrix {

    int[][] sumMatrix;

    public NumMatrix(int[][] matrix) {
        sumMatrix  = new int[matrix.length + 1][matrix[0].length + 1];
        for (int i = 1; i < sumMatrix.length; i++){
            int carry = 0;
            for (int j = 1; j < sumMatrix[0].length; j++){
                carry += matrix[i - 1][j - 1];
                sumMatrix[i][j] = sumMatrix[i - 1][j] + carry;
            }
        }
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) {
        int area1, area2, area3, area4;
        area1 = this.sumMatrix[row2 + 1][col2 + 1];
        area2 = this.sumMatrix[row2 + 1][col1];
        area3 = this.sumMatrix[row1][col2 + 1];
        area4 = this.sumMatrix[row1][col1];
        return area1 - area2 - area3 + area4;
        
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */