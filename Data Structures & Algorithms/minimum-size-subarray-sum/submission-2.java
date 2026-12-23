class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int l = 0, r = 0, sum = 0, res = Integer.MAX_VALUE;
        for (r = 0; r < nums.length; r++){
            sum += nums[r];
            while(true){
                if (sum - nums[l] >= target){
                    sum -= nums[l];
                    l++;
                } else break;
            }
            if (sum >= target) res = Math.min(res, r - l + 1);
        }
        if (sum < target) return 0;
        else return res;
    }
}