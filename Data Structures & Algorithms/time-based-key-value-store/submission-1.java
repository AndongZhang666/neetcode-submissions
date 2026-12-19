class TimeMap {
    private Map<String, Map<Integer, String>> map;

    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        Map<Integer, String> submap;
        if (map.containsKey(key)){
            submap = map.get(key);
        } else {
            submap = new HashMap<>();
        }
        submap.put(timestamp, value);
        map.put(key, submap);
    }
    
    public String get(String key, int timestamp) {
        if (!map.containsKey(key)) return "";
        Map<Integer, String> submap = map.get(key);
        Set<Integer> times = submap.keySet();
        int prev = -1;
        for (int time : times) {
            if (time > prev && time <= timestamp) {
                prev = time;
            }
        }
        if (prev == -1) return "";
        else return submap.get(prev);
    }
}
