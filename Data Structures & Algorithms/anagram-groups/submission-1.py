class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        res_dict = defaultdict(list)
        for s in strs:

            ss = ''.join(sorted(s))
            res_dict[ss].append(s)
        
        return list(res_dict.values())