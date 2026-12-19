class Solution {
    public int search(int[] nums, int target) {
        int l = 0;
        int r = nums.length - 1;
        if (nums.length == 1) {
            return target == nums[0] ? 0 : -1;
        } else if (nums.length == 2) {
            if (target == nums[0]){
                return 0;
            } else if (target == nums[1]) {
                return 1;
            } else {
                return -1;
            }
        }
        while (r - l > 1){
            int mid = (r + l) / 2;
            if (nums[l] == target){
                return l;
            } else if (nums[r] == target){
                return r;
            } else if (nums[mid] == target){
                return mid;
            }


            // if (nums[mid] > nums[l] && (target > nums[mid] || target < nums[r])) {
            //     l = mid;
            // }
            // else if (nums[mid] > nums[l] && target < nums[mid] ){
            //     r = mid;
            // } else if (nums[mid] < nums[l] && target > nums[r]){
            //     r = mid;
            // } else if (nums[mid] < nums[l] && target < nums[r]){
            //     l = mid;
            // }
                        
            if (nums[mid] > nums[l]){
                if (target < nums[mid] && target > nums[l]){
                    r = mid;
                } else {
                    l = mid;
                }
            } else {
                if (target < nums[r] && target > nums[mid]){
                    l = mid;
                } else {
                    r =mid;
                }
            }
        }

        return -1;
    }
}
