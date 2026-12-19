# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution:
    def hasCycle(self, head: Optional[ListNode]) -> bool:
        index = 0

        while True:
            if not head:
                return False
            elif hasattr(head, 'index'):
                return True
            
            head.index = index
            index += 1
            head = head.next
