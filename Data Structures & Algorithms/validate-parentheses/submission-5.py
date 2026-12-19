class Solution:
    def isValid(self, s: str) -> bool:
        dictB = {'(': ')', '[': ']', '{': '}'}
        
        stack = []

        for ch in s:
            if ch in dictB.keys():
                stack.append(ch)
            elif len(stack) == 0 or dictB[stack.pop()] != ch:
                return False
        
        return len(stack) == 0
                