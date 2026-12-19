class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++){
            set.add(nums[i]);
        }
        int longest = 0;
        for (int value: set) {
            if (!set.contains(value - 1)){
                int count = 1;
                while (set.contains(value + count)){
                    count++;
                }
            longest = longest >= count ? longest : count;
            }
        }
        return longest;
    }
}
