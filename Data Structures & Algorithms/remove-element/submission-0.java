class Solution {
    public int removeElement(int[] nums, int val) {
        int count = 0;
        for (int num : nums){
            if (num == val) count++;
        }
        for (int i = 0; i < nums.length - count; i++){
            if (nums[i] == val){
                for (int j = nums.length - 1; j >= 0; j--){
                    if (nums[j] != val){
                        nums[i] = nums[j];
                        nums[j] = val;
                        break;
                    }
                }
            }
        }
        return nums.length - count;
    }
}