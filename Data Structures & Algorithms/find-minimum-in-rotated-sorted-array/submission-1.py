class Solution:
    def findMin(self, nums: List[int]) -> int:
        prev = -1000
        for i in nums[1:]:
            if i < nums[0]:
                return i
        return nums[0]