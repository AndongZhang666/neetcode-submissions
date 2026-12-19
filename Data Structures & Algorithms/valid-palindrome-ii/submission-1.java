class Solution {
    public boolean validPalindrome(String s) {
        boolean res = true;
        int l = 0, r = s.length() - 1;
        while (l < r){
            if (s.charAt(l) != s.charAt(r)){
                res = false;
                break;
            }
            l++;
            r--;
        }
        if (res) return res;
        int l1 = l + 1;
        int r1 = r - 1;
        res = true;
        while (l1 < r){
            if (s.charAt(l1) != s.charAt(r)){
                res = false;
                break;
            }
            l1++;
            r--;
        }
        if (res) return res;
        res = true;
        while (l < r1){
            if (s.charAt(l) != s.charAt(r1)){
                res = false;
                break;
            }
            l++;
            r1--;
        }
        return res;
    }
}