class Solution:
    def hammingWeight(self, n: int) -> int:
        times = 0
        for i in range(32):
            if (1 << i) & n:
                times += 1
        return times