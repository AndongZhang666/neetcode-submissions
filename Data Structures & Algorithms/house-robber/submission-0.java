class Solution {

    int[] money;

    public int rob(int[] nums) {

        if (nums.length == 1){
            return nums[0];
        }
        else if (nums.length == 2){
            return Math.max(nums[0], nums[1]);
        }

        money = new int[nums.length];
        money[0] = nums[0];
        money[1] = Math.max(nums[0], nums[1]);

        for (int i = 2; i < nums.length; i++){
            add(nums, i);
        }

        return Math.max(money[nums.length - 1], money[nums.length - 2]);
    }

    public void add(int[] nums, int curr){
        if (nums[curr] + money[curr - 2] > money[curr - 1]){
            money[curr] = nums[curr] + money[curr - 2];
        }
        else{
            money[curr] = money[curr - 1];
        }
    }
}
