class Solution {
    public int[] productExceptSelf(int[] nums) {
        int product = 1;
        boolean hasZero = false;
        boolean hasTwoZero = false;
        
        for(int i = 0; i < nums.length; i++){
            if (nums[i] != 0){
                product *= nums[i];
            }
            else if (!hasZero){
                hasZero = true;
            }
            else{
                hasTwoZero = true;
            }
        }

        int[] res = new int[nums.length];
        if (hasTwoZero){
            return res;
        }
        for(int i = 0; i < nums.length; i++){
            if (!hasZero){
                res[i] = product / nums[i];
            }
            else if (nums[i] != 0){
                res[i] = 0;
            }
            else{
                res[i] = product;
            }
        }
        return res;
    }
}  
