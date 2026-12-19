class Solution {
    public String longestPalindrome(String s) {
        int resIndex = 0;
        int maxLen = 0;

        if (s.length() == 1){
            return s;
        } 
        else if (s.length() == 2 && s.charAt(0) == s.charAt(1)){
            return s;
        }

        // odd
        for (int i = 0; i < s.length(); i++){
            int len = 1;
            for (int j = 1; j <= i && j < s.length() - i; j++){
                if (s.charAt(i - j) == s.charAt(i + j)){
                    len += 2;
                } else {
                    break;
                }
            }
            if (len != 1 && len > maxLen){
                resIndex = i - (len - 1) / 2;
                maxLen = len;
            }
        }

        // even
        for (int i = 0; i < s.length(); i++){
            int len = 0;
            for (int j = 0; j <= i && j < s.length() - i - 1; j++){
                if (s.charAt(i - j) == s.charAt(i + j + 1)){
                    len += 2;
                } else {
                    break;
                }
            }
            if (len != 1 && len > maxLen){
                resIndex = i + 1 - len / 2;
                maxLen = len;
            }
        }

        if (maxLen == 0){
            return s.substring(0, 1);
        }

        return s.substring(resIndex, resIndex + maxLen);
    }
}
