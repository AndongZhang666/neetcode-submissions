# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution:
    def mergeTwoLists(self, list1: Optional[ListNode], list2: Optional[ListNode]) -> Optional[ListNode]:
        
        head = ListNode()
        node = head
        while list1 or list2:

            if not list1:
                node.next = list2
                return head.next
            elif not list2:
                node.next = list1
                return head.next

            val1 = list1.val
            val2 = list2.val

            if val1 <= val2:
                node.next = list1
                temp = list1.next
                node.next.next = None
                list1 = temp
                node = node.next
            else:
                node.next = list2
                temp = list2.next
                node.next.next  = None
                list2 = temp
                node = node.next

        return head.next
            
                