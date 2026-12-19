class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        Set<Set<Integer>> all = new HashSet<>();
        all.add(new HashSet<>());
        for (int i = 0; i < nums.length; i++){
            Set<Set<Integer>> temp = new HashSet<>();
            for (Set sub: all){
                for (int num: nums){
                    if (sub.size() >= i){
                        Set<Integer> newSub = new HashSet<>(sub);
                        newSub.add(num);
                        temp.add(newSub);
                    }
                }
            }
            all.addAll(temp);
        }

        List<List<Integer>> res = new ArrayList<>();
        for (Set<Integer> sub : all){
            res.add(new ArrayList<>(sub));
        }
        return res;
    }
}
