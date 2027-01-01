class Solution {
    public String reorganizeString(String s) {
        Map<Character, Integer> map = new HashMap<>();
        int max = 0;
        for (int i = 0; i < s.length(); i++){
            int count = map.getOrDefault(s.charAt(i), 0) + 1;
            max = Math.max(max, count);
            map.put(s.charAt(i), count);
        }
        int legal = s.length() % 2 == 0 ? s.length() / 2 : s.length() / 2 + 1;
        if (max > legal) return "";
        PriorityQueue<Map.Entry<Character, Integer>> pq = new PriorityQueue<>((x, y) -> {
            return y.getValue() - x.getValue();
        });
        for (Map.Entry<Character, Integer> entry: map.entrySet()){
            pq.offer(entry);
        }
        StringBuilder sb = new StringBuilder();
        char last = ' ';
        while(!pq.isEmpty()){
            Map.Entry<Character, Integer> temp1 = pq.poll();
            if (last != temp1.getKey()) {
                last = temp1.getKey();
                if (temp1.getValue() != 1){
                    temp1.setValue(temp1.getValue() - 1);
                    pq.offer(temp1);
                }
            } else {
                Map.Entry<Character, Integer> temp2 = pq.poll();
                pq.offer(temp1);
                last = temp2.getKey();
                if (temp2.getValue() != 1){
                    temp2.setValue(temp2.getValue() - 1);
                    pq.offer(temp2);
                }
            }
            sb.append(last);
        }
        return sb.toString();
    }
}