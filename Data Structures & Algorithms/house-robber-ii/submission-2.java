class Solution {
    public int rob(int[] nums) {
        int tempMax1 = 0;
        int tempMax2 = 0;
        int rob0 = nums[0];
        
        if (nums.length == 1) return nums[0];
        if (nums.length == 2) return Math.max(nums[0], nums[1]);
        if (nums.length == 3) return Math.max(Math.max(nums[0], nums[1]), nums[2]);

        int rob1 = Math.max(nums[0], nums[1]);

        for (int i = 2; i < nums.length - 1; i++){
            tempMax1 = Math.max((rob0 + nums[i]), rob1);
            rob0 = rob1;
            rob1 = tempMax1;
        }

        rob0 = nums[1];
        rob1 = Math.max(nums[1], nums[2]);
                for (int i = 3; i < nums.length; i++){
            tempMax2 = Math.max((rob0 + nums[i]), rob1);
            rob0 = rob1;
            rob1 = tempMax2;
        }

        return Math.max(tempMax1, tempMax2);
    }
}
