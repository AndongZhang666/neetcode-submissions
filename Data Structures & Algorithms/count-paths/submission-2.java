class Solution {
    public int uniquePaths(int m, int n) {
        long res = 1L;
        int num1 = (m + n) - 1;
        for (int i = 1; i < m; i++){
            res *= (num1 - i);
            res /= i;
        }
        return (int) res;
    }
}
