class Solution {
    int[] memo;
    public int minCostClimbingStairs(int[] cost) {
        memo = new int[cost.length];
        for (int i = 0; i < memo.length; i++){
            memo[i] = -1;
        }
        return Math.min(dfs(cost, 0), dfs(cost, 1));        
    }

    public int dfs(int[] cost, int index){
        if (index >= cost.length) return 0;
        if (memo[index] != -1) return memo[index];
        int minStep = cost[index] + Math.min(dfs(cost, index + 1), dfs(cost, index + 2));
        memo[index] = minStep;
        return minStep;
    }
}
