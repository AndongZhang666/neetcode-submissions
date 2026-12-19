class PrefixTree {

    Map<Character, PrefixTree> children;
    boolean end;

    public PrefixTree() {
        this.children = new HashMap<>();
        this.end = true;
    }

    public void insert(String word) {
        System.out.println("insert");
        PrefixTree curr = this;
        for (char c: word.toCharArray()){
            if (!curr.children.containsKey(c)){
                PrefixTree child = new PrefixTree();
                child.end = false;
                curr.children.put(c, child);
            }
            curr = curr.children.get(c);
        }
        curr.end = true;
    }

    public boolean search(String word) {
        PrefixTree curr = this;
        for (char c: word.toCharArray()){
            if (curr.children.containsKey(c)) {
                curr = curr.children.get(c);
            } else {
                return false;
            }
        }
        return curr.end;
    }

    public boolean startsWith(String prefix) {
        PrefixTree curr = this;
        for (char c: prefix.toCharArray()){
            if (curr.children.containsKey(c)){
                curr = curr.children.get(c);
            }
            else {
                return false;
            }
        }
        return true;
    }
}
