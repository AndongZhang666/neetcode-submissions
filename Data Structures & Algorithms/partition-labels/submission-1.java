class Solution {
    public List<Integer> partitionLabels(String s) {
        Map<Character, Integer> map = new HashMap<>();
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            map.put(c, i);
        }
        int l = 0, size = 0, r = 0;
        while (l <= s.length() - 1){
            r = Math.max(r, map.get(s.charAt(l)));
            if (l < r){
                size++;
            } else {
                res.add(size + 1);
                size = 0;
            }
            l++;
        }
        return res;
    }
}
