class Solution {
    int[] counts;
    int max = 0;
    public int lengthOfLIS(int[] nums) {
        counts = new int[nums.length];
        for (int i = 0; i < nums.length; i++){
            counts[i] = 1;
        }

        for (int i = nums.length - 1; i >= 0; i--){
            addCount(nums, i);
        }

        int maxLen = 0;
        for (int i = 0; i < counts.length; i++){
            if (counts[i] > maxLen) {
                maxLen = counts[i];
            }
        }

        return maxLen;
    
    }

    public void addCount(int[] nums, int cur){
        int max_idx= -1;
        int max_count = 0;
        for (int i = cur + 1; i < nums.length; i++){
            if (nums[cur] < nums[i] && counts[i] > max_count){
                max_idx = i;
                max_count = counts[i];
            }
        }
        
        counts[cur] = counts[cur] + max_count;
        System.out.println("cur"+ cur + "count"+ counts[cur]);
    }
}