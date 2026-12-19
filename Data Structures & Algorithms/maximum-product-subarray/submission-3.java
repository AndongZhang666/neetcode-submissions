class Solution {
    public int maxProduct(int[] nums) {
        int res = Integer.MIN_VALUE;
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> tempList = new ArrayList<>();
        for (int i = 0; i < nums.length; i++){
            if (nums[i] != 0) {
                tempList.add(nums[i]);
            }
            else {
                res = 0;
                list.add(tempList);
                tempList = new ArrayList<>();
            }
        }
        if (!tempList.isEmpty()) list.add(tempList);

        for (List<Integer> sublist : list){
            int negs = 0;
            int negsLeft = sublist.size();
            int negsRight = -1;
            for (int i = 0; i < sublist.size(); i++){
                if (sublist.get(i) < 0) {
                    negs++;
                    if (i < negsLeft) negsLeft = i;
                    if (i > negsRight) negsRight = i;
                }
            }

            System.out.println("l, r: " + negsLeft + " " + negsRight);

            // need = negs % 2 == 0 ? negs : negs - 1;
            if (negs % 2 == 0){
                res = Math.max(res, getProd(sublist, 0, sublist.size() - 1));
            }
            else{
                res = Math.max(res, getProd(sublist, 0, negsRight - 1));
                res = Math.max(res, getProd(sublist, negsLeft + 1, sublist.size() - 1));
            }
        }

        return res;
    }

    public int getProd(List<Integer> list, int l, int r){
        if (list.size() == 1) return list.get(0);
        if (l > r) return Integer.MIN_VALUE;
        int res = 1;
        for (int i = l; i <= r; i++){
            res *= list.get(i);
        }
        return res;
    }
}
