class Solution {
    int[] memo;
    public int jump(int[] nums) {
        memo = new int[nums.length];
        Arrays.fill(memo, -1);
        if (nums.length == 1) return 0;
        return dfs(nums, 0);
    }

    public int dfs(int[] nums, int index){
        if (memo[index] != -1) return memo[index];
        if (nums[index] + index >= nums.length - 1) {
            memo[index] = 1;
            return memo[index];
        }
        if (nums[index] == 0) {
            memo[index] = Integer.MAX_VALUE - 1;
            return memo[index];
        }
        memo[index] = Integer.MAX_VALUE - 1;
        for (int i = index + 1; i <= index + nums[index]; i++){
            memo[index] = Math.min(memo[index], dfs(nums, i) + 1);
        }
        return memo[index];
    }
}
