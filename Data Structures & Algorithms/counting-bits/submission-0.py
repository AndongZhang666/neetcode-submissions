class Solution:
    def countBits(self, n: int) -> List[int]:
        result = []
        for i in range(0, n + 1):
            total = 0
            for j in range(32):
                if (1 << j) & i:
                    total += 1
            result.append(total)
        return result