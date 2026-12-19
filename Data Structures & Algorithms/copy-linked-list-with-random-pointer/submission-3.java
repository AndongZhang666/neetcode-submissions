/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) return null;
        Map<Node, Integer> map = new HashMap<>();
        List<Node> nodesOri = new ArrayList<>();
        List<Node> nodesNew = new ArrayList<>();
        Node copy = head;
        int first = head.val;
        int count = 0;
        while(head != null){
            nodesOri.add(head);
            nodesNew.add(new Node(head.val));
            map.put(head, count);
            head = head.next;
            count++;
        }
        while(copy != null){
            Node nodeF = nodesNew.get(map.get(copy));
            Node nodeN;
            Node nodeR;
            if (copy.next == null){
                nodeN = null;
            } else {
                nodeN = nodesNew.get(map.get(copy.next));
            }
            
            if (copy.random == null){
                nodeR = null;
            } else {
                nodeR = nodesNew.get(map.get(copy.random));
            }
            
            nodeF.next = nodeN;
            nodeF.random = nodeR;
            copy = copy.next;
        }
        return nodesNew.get(0);
    }
}
