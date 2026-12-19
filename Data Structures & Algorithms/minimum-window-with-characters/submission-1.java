class Solution {
    public String minWindow(String s, String t) {
        Map<Character, Integer> map = new HashMap<>();
        Map<Character, Integer> window = new HashMap<>();
        String res = "";
        int l = 0;
        int len = s.length() + 1;
        for (char ch : t.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        for (int r = 0; r < s.length(); r++){
            char ch = s.charAt(r);
            if (!map.containsKey(ch)){
                continue;
            }

            window.put(ch, window.getOrDefault(ch, 0) + 1);

            while (satisfy(map, window)) {
                if (r - l + 1 < len){
                    len = r - l + 1;
                    res = s.substring(l, r + 1);
                }
                char leftChar = s.charAt(l);
                if (window.containsKey(leftChar)){
                    window.put(leftChar, window.get(leftChar) - 1);
                }
                l++;
            }
        }
        return res;
    }

    public static boolean satisfy(Map<Character, Integer> map, Map<Character, Integer> window){
        boolean res = true;
        for (var entry: map.entrySet()){
            if (window.getOrDefault(entry.getKey(), 0) < entry.getValue()) {
                res= false;
            }
        }
        return res;
    }
}
