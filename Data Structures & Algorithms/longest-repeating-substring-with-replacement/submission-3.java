class Solution {
    public int characterReplacement(String s, int k) {
        int l = 0, r = 0, max = 0;
        while( l < s.length()){
            char ch = s.charAt(l);
            int i = l + 1, count = 1, replace = k;
            while (replace >= 0 && i < s.length()){
                if (s.charAt(i) != ch){
                    replace--;
                    if (r == l){
                        r = i;
                    }
                }
                if (replace < 0){
                    replace = 0;
                    break;
                }
                count++;
                i++;
            }
            max = Math.max(max, count + replace);
            if (l == r) break;
            l = r;
        }
        return Math.min(max, s.length());

    }
}
