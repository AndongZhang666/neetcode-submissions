class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int l = 0;
        int r = numbers.length - 1;
        while (l < r){
            int small = numbers[l];
            int large = numbers[r];
            if (small + large > target){
                r--;
            }
            else if (small + large < target){
                l++;
            }
            else {
                return new int[]{l+1, r+1};
            }
        }
        return null;
    }
}
