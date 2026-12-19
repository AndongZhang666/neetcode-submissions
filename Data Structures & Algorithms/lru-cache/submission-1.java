class LRUCache {
    private int cap;
    private HashMap<Integer, Node> cache;
    private Node left;
    private Node right;

    public LRUCache(int capacity) {
        this.cap = capacity;
        this.cache = new HashMap<>();
        this.left = new Node(0, 0);
        this.right = new Node(0, 0);
        left.next = right;
        right.prev = left;
    }
    
    public int get(int key) {
        if (cache.containsKey(key)){
            Node node = this.cache.get(key);
            remove(node);
            insert(node);
            return node.val;
        } else return -1;

    }
    
    public void put(int key, int value) {
        if (cache.containsKey(key)){
            Node node = cache.get(key);
            remove(node);
            node.val = value;
            insert(node);
            cache.put(key, node);
        } else {
            Node node = new Node(key, value);
            insert(node);
            cache.put(key, node);
        }

        if (cache.size() > this.cap){
            Node first = this.left.next;
            remove(first);
            this.cache.remove(first.key);
        }
    }

    public void remove(Node node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    public void insert(Node node){
        Node prev = this.right.prev;
        prev.next = node;
        node.prev = prev;
        this.right.prev = node;
        node.next = this.right;
    }
}

public class Node {
    int key;
    int val;
    Node prev;
    Node next;

    public Node(int key, int val){
        this.key = key;
        this.val = val;
        this.prev = null;
        this.next = null;
    }
}