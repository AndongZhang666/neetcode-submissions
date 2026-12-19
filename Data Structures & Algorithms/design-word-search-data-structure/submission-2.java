class WordDictionary {

    TrieNode node;

    public WordDictionary() {
        node = new TrieNode();
    }

    public void addWord(String word) {
        node.addWord(word);
    }

    public boolean search(String word) {
        return node.search(word);
    }
}

public class TrieNode{
    char val;
    Set<TrieNode> children;
    boolean end;

    public TrieNode(){
        children = new HashSet<>();
        end = false;
    }

    public TrieNode(char c){
        this.val = c;
        children = new HashSet<>();
        end = false;
    }

    public void addWord(String word) {
        if (word.length() == 0){
            return;
        }
        for (TrieNode child: this.children) {
            if (child.val == word.charAt(0)) {
                if (word.length() > 1){
                    child.addWord(word.substring(1));
                }else{
                    child.end = true;
                }
                return;
            }
        }

        TrieNode n = new TrieNode(word.charAt(0));
        this.children.add(n);
        if (word.length() == 1) n.end = true;
        else n.addWord(word.substring(1));
        return;
    }

    public boolean search(String word) {
        if (word.length() == 1) {
            for (TrieNode child : this.children) {
                if ((child.val == word.charAt(0) || word.equals(".")) && child.end) return true;
            }
            return false;
        }
        boolean find = false;
        for (TrieNode child : this.children) {
            if ((child.val == word.charAt(0) || word.charAt(0) == '.')) {
                if (child.search(word.substring(1))) find = true;
            }
        }
        if (find) return true;
        else return false;
    }
}