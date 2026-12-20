class Solution {
    public int searchInsert(int[] nums, int target) {
        if (target > nums[nums.length - 1]) return nums.length;
        else if (target < nums[0]) return 0;
        else return dfs(nums, target, 0, nums.length - 1);
    }

    public int dfs(int[] nums, int target, int start, int end){
        if (end - start <= 1){
            if (target == nums[start]) return start;
            if (target == nums[end]) return end;
            else return end;
        }
        int mid = (start + end) / 2;
        if (target == nums[mid]) return mid;
        else if (target < nums[mid]) return dfs(nums, target, start, mid);
        else return dfs(nums, target, mid, end);
    }
}