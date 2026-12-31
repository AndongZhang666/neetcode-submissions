class Solution {
    public int firstMissingPositive(int[] nums) {
        boolean[] copy = new boolean[nums.length + 1];
        for (int num: nums){
            if (num > 0 && num <= nums.length) copy[num] = true;
        }
        for (int i = 1; i < copy.length; i++){
            if (!copy[i]) return i;
        }
        return nums.length + 1;
    }
}