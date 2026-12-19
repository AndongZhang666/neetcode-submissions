class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res = new ArrayList<>();
        int rows = matrix.length;
        int cols = matrix[0].length;
        int cycle = 0;
        while (cycle < (Math.min(rows, cols) + 1) / 2) {
            int top = cycle, bottom = rows - 1 - cycle;
            int left = cycle, right = cols - 1 - cycle;

            // right
            for (int i = left; i <= right; i++) {
                res.add(matrix[top][i]);
            }
            // down
            for (int i = top + 1; i <= bottom; i++) {
                res.add(matrix[i][right]);
            }
            // left (only if there is a separate bottom row)
            if (top < bottom) {
                for (int i = right - 1; i >= left; i--) {
                    res.add(matrix[bottom][i]);
                }
            }
            // up (only if there is a separate left column)
            if (left < right) {
                for (int i = bottom - 1; i > top; i--) {
                    res.add(matrix[i][left]);
                }
            }
            cycle++;
        }
        return res;
    }
}