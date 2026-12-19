class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0) return false;
        int group = hand.length / groupSize;
        TreeMap<Integer, Integer> map = new TreeMap<>();
        for (int num : hand){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        while (!map.isEmpty()){
            int start = map.firstKey();
            int countStart = map.get(start);
            for (int j = start + 1; j < start + groupSize; j++){
                if (map.containsKey(j)){
                    int count = map.get(j);
                    if (count == countStart) map.remove(j);
                    else if (count > countStart) map.put(j, count - countStart);
                    else return false;
                } else return false;
            }
            map.remove(start);
        }
        return true;
    }
}
