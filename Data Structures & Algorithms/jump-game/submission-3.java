class Solution {
    public boolean canJump(int[] nums) {
        return forward(nums, nums.length - 1);
    }

    public boolean forward(int[] nums, int target){
        if (nums[0] >= target) return true;
        for (int i = target - 1; i >= 0; i--){
            if (nums[i] + i >= target){
                return forward(nums, i);
            }
        }
        return false;
    }
}
