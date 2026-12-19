class Solution:
    def reverseBits(self, n: int) -> int:
        n_str = bin(n)[2:]
        n_str = '0' * (32 - len(n_str)) + n_str
        n_reverse_str = n_str[::-1]
        n_reverse = int(n_reverse_str, 2)
        return n_reverse