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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode copy1 = l1;
        ListNode copy2 = l2;
        ListNode resHead = new ListNode();
        ListNode temp = resHead;
        int carry = 0;
        int num1;
        int num2;
        while( copy1 != null || copy2 != null || carry != 0){
            if (copy1 != null) num1 = copy1.val;
            else num1 = 0;
            if (copy2 != null) num2 = copy2.val;
            else num2 = 0;
            temp.next = new ListNode((num1 + num2 + carry) % 10);
            carry  = (num1 + num2 + carry) / 10;
            temp = temp.next;
            if (copy1 != null) copy1 = copy1.next;
            if (copy2 != null) copy2 = copy2.next;
        }
        return resHead.next;
    }
}
