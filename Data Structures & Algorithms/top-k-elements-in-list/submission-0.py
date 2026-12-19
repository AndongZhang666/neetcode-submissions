class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        d = {}
        for num in nums:
            d[num] = d.get(num) + 1 if d.get(num) is not None else 0
        sorted_d = dict(sorted(d.items(), key=lambda x: x[1], reverse=True))
        res = list(sorted_d.keys())[0:k]
        return res