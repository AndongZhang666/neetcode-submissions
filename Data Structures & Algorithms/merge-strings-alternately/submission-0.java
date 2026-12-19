class Solution {
    public String mergeAlternately(String word1, String word2) {
        int stop = Math.min(word1.length(), word2.length());
        StringBuilder s = new StringBuilder();
        for ( int  i = 0; i < stop; i++){
            s.append(word1.charAt(i));
            s.append(word2.charAt(i));
        }
        if (word1.length() > stop) s.append(word1.substring(stop));
        if (word2.length() > stop) s.append(word2.substring(stop));
        return s.toString();
    }
}