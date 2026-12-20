class Solution {
    public void sortColors(int[] nums) {
        int l = 0, r = nums.length - 1, i = 0;
        while(i <= r){
            if (nums[l] == 0){
                l++;
                i++;
                continue;
            }
            if (nums[r] == 2){
                r--;
                continue;
            }

            if (nums[i] == 0){
                swap(nums, i, l);
            } else if (nums[i] == 2){
                swap(nums, i, r);
            } else i++;
        }
    }

    public void swap(int[] nums, int p1, int p2){
        int temp = nums[p1];
        nums[p1] = nums[p2];
        nums[p2] = temp;
    }
}