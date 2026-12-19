class Solution:

    def encode(self, strs: List[str]) -> str:
        encoded = []
        for s in strs:
            encoded.append(str(len(s)))
            encoded.append('#')
            encoded.append(s)
        return ''.join(encoded)

    def decode(self, s: str) -> List[str]:
        res = []
        i = 0
        while i < len(s) - 1:
            
            j = i

            while j < len(s):
                
                j += 1
                if s[j] != '#':
                    continue
                else:
                    len_int = int(s[i:j])
                    i = j + 1 + len_int
                    res .append(s[j+1 : i])
                    break
        return res
                    
