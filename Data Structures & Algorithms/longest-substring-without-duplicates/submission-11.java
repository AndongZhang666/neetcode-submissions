class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int l =  0, max = 0, current = 0;
        if (s == null || s.length() == 0){
            return 0;
        }
        else if (s.length() == 1){
            return 1;
        }
        for (int r = 0; r < s.length(); r++) {
            
            if (!set.contains(s.charAt(r))) {
                if (r == s.length() - 1) {
                    return max = Math.max(max, r - l + 1);
                }
                set.add(s.charAt(r));
            }
            else {
                max = Math.max(max, r - l);
                for (int i = l; i <= r; i++){
                    if (set.contains(s.charAt(r))){
                        set.remove(s.charAt(i));
                    }
                    else {
                        l = i;
                        break;
                    }
                }
                set.add(s.charAt(r));
            }
        }

        return max;
    }
}
