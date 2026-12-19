class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        if (matrix.length == 1 && matrix[0].length == 1 && matrix[0][0] == target) return true;
        if (matrix.length == 0 || matrix[0].length == 0) return false;
        int up = 0;
        int down = matrix.length - 1;
        while(up <= down) {
            int vMid = (up + down) / 2;
            if (matrix[vMid][0] > target) {
                down = vMid - 1;
            } else if (matrix[vMid][0] < target) {
                up = vMid + 1;
            } else return true;
        }

        if (down < 0) return false;

        int left = 0;
        int right = matrix[0].length - 1;
        while(left <= right){
            int hMid = (left + right) / 2;
            if (matrix[down][hMid] > target){
                right = hMid - 1;
            } else if (matrix[down][hMid] < target){
                left = hMid + 1;
            }else return true;
        }
        return false;
    }
}
