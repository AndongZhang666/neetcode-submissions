class Solution {
    private Map<Integer, Boolean> map;
    public boolean wordBreak(String s, List<String> wordDict) {
        map = new HashMap<>();
        map.put(s.length(), true);
        return dfs(s, wordDict, 0);
    }

    public boolean dfs(String s, List<String> wordDict, int i){
        if (map.containsKey(i)){
            return map.get(i);
        }

        for (String word: wordDict){
            if (word.length() + i <= s.length() && s.substring(i, word.length() + i).equals(word)){
                if (dfs(s, wordDict, i + word.length())){
                    map.put(i, true);
                    return true;
                }
            }
        }
        map.put(i, false);
        return false;
    }
}
