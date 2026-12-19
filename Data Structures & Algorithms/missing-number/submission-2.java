class Solution {
    public int missingNumber(int[] nums) {
        int summ = 0;
        for (int i = 0; i < nums.length; i++){
            summ += nums[i];
        }
        return (1 + nums.length) * nums.length / 2 - summ;
    }
}
