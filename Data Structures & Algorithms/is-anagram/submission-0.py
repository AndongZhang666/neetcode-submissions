class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        
        def appearance(word:str) -> dict:
            dict_word = {}
            for ch in word:
                dict_word[ch] = dict_word.get(ch, 0) + 1
            return dict_word

        dict_s = appearance(s)
        dict_t = appearance(t)

        if dict_s == dict_t:
            return True
        else:
            return False
