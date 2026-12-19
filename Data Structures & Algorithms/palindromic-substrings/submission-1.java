class Solution {
    public int countSubstrings(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++){

            for (int j = 0; j <= i && j < s.length() - i - 1; j++){
                if (s.charAt(i - j) == s.charAt(i + j + 1)){
                    count++;
                } else {
                    break;
                }
            }

            for (int j = 1; j <= i && j < s.length() - i; j++){
                if (s.charAt(i - j) == s.charAt(i + j)){
                    count++;
                } else {
                    break;
                }
            }

            count++;
        }

        return count;
    }
}
