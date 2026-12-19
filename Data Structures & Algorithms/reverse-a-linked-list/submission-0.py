# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution:
    def reverseList(self, head: Optional[ListNode]) -> Optional[ListNode]:

        if not head:
            return head
        stack = []
        node = head
        while node is not None:
            stack.append(node)
            node = node.next
        for i in range(len(stack) - 1, 0, -1):
            print(i)
            stack[i].next = stack[i - 1]

        stack[0].next = None
        return stack[-1]