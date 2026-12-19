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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int count = 1;
        ListNode copy = head;
        ListNode temp = head;
        while (copy.next != null){
            count += 1;
            copy = copy.next;
        }
        int index = count - n;
        if (index == 0){
            head = head.next;
            return head;
        } else{
            for (int i = 1; i < index; i++){
                temp = temp.next;
            }
            temp.next = temp.next.next;
        }
        return head;
    }
}
