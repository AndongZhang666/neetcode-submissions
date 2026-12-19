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
    public void reorderList(ListNode head) {
        ListNode slow = head;
        ListNode fast = head.next;
        while (fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode curr;
        curr = slow.next;
        slow.next = null;
        

        ListNode next;
        ListNode prev = null;

        while (curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        ListNode newHead = prev;
        ListNode oriHead = head;
        while(newHead != null){
            ListNode temp1  = oriHead.next;
            oriHead.next = newHead;
            newHead = newHead.next;
            oriHead.next.next = temp1;
            oriHead = oriHead.next.next;
        }
        
    }
}
