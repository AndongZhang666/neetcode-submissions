class Solution {
    public int removeDuplicates(int[] nums) {
        int p = 0;
        int temp = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++){
            if (nums[i] != temp){
                nums[p++] = nums[i];
            }
            temp = nums[i];
        }
        return p;
    }
}