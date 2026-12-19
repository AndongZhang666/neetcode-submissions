class Solution {
    public String longestCommonPrefix(String[] strs) {
        int res = -1;
        boolean flag = false;
        for(int i = 0; i < strs[0].length(); i++){
            char c = strs[0].charAt(i);
            for (int j = 0; j < strs.length; j++){
                if (strs[j].length() <= i || strs[j].charAt(i) != c){
                    res = i;
                    flag = true;
                    break;
                }
            }
            if (flag) break;
        }
        if (res == -1) return strs[0];
        else if (res == 0) return "";
        else return strs[0].substring(0, res);
    }
}