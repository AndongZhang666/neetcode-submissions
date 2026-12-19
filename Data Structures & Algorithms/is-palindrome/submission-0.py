class Solution:
    def isPalindrome(self, s: str) -> bool:

        s_clean = ''
        for ch in s:
            if ch.isalnum():
                s_clean += ch.lower()

        s_reverse = s_clean[::-1]

        return s_clean == s_reverse