/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode copy = head;
        ListNode res = new ListNode();
        ListNode pRes = res;
        int count = 0;
        while (copy != null){
            count++;
            copy = copy.next;
        }
        int groups = count / k;
        int rem = count % k;
        ListNode pOri = head;
        Deque<ListNode> q = new ArrayDeque<>();
        for (int i = 0; i < groups; i++){
            for (int j = 0; j < k; j++){
                q.push(pOri);
                pOri = pOri.next;
            }
            for (int j = 0; j < k; j++){
                pRes.next = q.pop();
                pRes = pRes.next;
            }
        }
        pRes.next = pOri;
        return res.next;
    }
}
