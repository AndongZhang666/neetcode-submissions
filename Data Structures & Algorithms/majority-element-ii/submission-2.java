class Solution {
    public List<Integer> majorityElement(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        Set<Integer> resSet = new HashSet<>();
        for (int num : nums){
            int count = map.getOrDefault(num, 0) + 1;
            map.put(num, count);
            if (count > nums.length / 3 ){
                resSet.add(num);
            }
        }
        return new ArrayList<>(resSet);

    }
}