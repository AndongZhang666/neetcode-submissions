class Solution {
    public void rotate(int[] nums, int k) {
        int[] copy = new int[nums.length];
        for (int  i = 0; i < nums.length; i++) {
            int newIndex = (i + k) % nums.length;
            copy[newIndex] = nums[i];
        }
        for (int i = 0; i < nums.length; i++){
            nums[i] = copy[i];
        }
        return;
    }
}