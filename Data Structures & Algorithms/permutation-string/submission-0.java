class Solution {

    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) return false;
        Queue<Character> q = new ArrayDeque<>();
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s1.length(); i++){
            int charCount = map.getOrDefault(s1.charAt(i), 0);
            map.put(s1.charAt(i), ++charCount);
        }
        for (int i = 0; i < s2.length(); i++){
            char ch = s2.charAt(i);
            if (map.containsKey(ch)){
                int charCount = map.get(ch);
                map.put(ch, --charCount);
            }
            q.add(ch);
            if (q.size() > s1.length()){
                char ex = q.poll();
                if (map.containsKey(ex)) map.put(ex, map.get(ex) + 1);
            }
            Set<Integer> set = new HashSet<>(map.values());
            if (set.size() == 1 && set.contains(0)) return true;
        }
        return false;
    }
}
