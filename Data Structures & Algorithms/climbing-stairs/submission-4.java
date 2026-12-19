class Solution {
    
    int[] cache;

    public int climbStairs(int n) {
        cache = new int[n];
        for (int i = 0; i < n; i++){
            cache[i] = -1;
        }
        return climb(n, 0);
    }

    public int climb(int n, int curr){
        if (curr > n){
            return 0;
        }

        if (curr == n){
            return 1;
        }

        if (cache[curr] != -1){
            return cache[curr];
        }

        cache[curr] = climb(n, curr + 1) + climb(n, curr + 2);
        return cache[curr];


    }

    // public int climbStairs(int n) {
    //     return climb(n, 0);
    // }

    // public int climb(int n, int curr){
    //     if (curr > n){
    //         return 0;
    //     }
    //     if (curr == n){
    //         return 1;
    //     }

    //     return climb(n, curr + 1) + climb(n, curr + 2);
    // }
}
