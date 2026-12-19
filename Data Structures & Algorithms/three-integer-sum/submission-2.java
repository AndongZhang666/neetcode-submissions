class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < nums.length - 2; i++){
            if (i != 0 && (nums[i] == nums[i - 1])){
                continue;
            }
            if (nums[i] > 0) break;
            int l = i + 1;
            int r = nums.length - 1;
            while (r > l){
                if (nums[i] + nums[l] + nums[r] == 0){
                    res.add(new ArrayList<Integer>(List.of(nums[i], nums[l], nums[r])));
                    // res.add(Arrays.asList(nums[i], nums[l], nums[r]));
                    r--;
                    l++;
                    while (l < r && nums[l] == nums[l - 1]){
                        l++;
                    }

                } else if (nums[i] + nums[l] + nums[r] < 0){
                    l++;
                } else {
                    r--;
                }
            }
        }
        return res;
    }
}
