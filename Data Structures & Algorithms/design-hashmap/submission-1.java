class MyHashMap {

    int[] entries;

    public MyHashMap() {
        entries = new int[1000001];
        for (int i = 0; i < entries.length; i++){
            entries[i] = -1;
        }
    }
    
    public void put(int key, int value) {
        entries[key] = value;
    }
    
    public int get(int key) {
        return entries[key];
    }
    
    public void remove(int key) {
        entries[key] = -1;
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */