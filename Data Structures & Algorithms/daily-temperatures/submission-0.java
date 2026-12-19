class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] res = new int[temperatures.length];
        res[n - 1] = 0;
        for (int i = n - 2; i >= 0; i--){
            int j = i + 1;
            while (j < n){
                if (temperatures[i] < temperatures[j]){
                    res[i] = j - i;
                    break;
                }
                else if (res[j] == 0){
                    res[i] = 0;
                    break;
                }
                else {
                    j += res[j];
                }
            }
        }
        return res;
    }
}
