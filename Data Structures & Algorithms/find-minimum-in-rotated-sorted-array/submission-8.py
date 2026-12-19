class Solution:
    def findMin(self, nums: List[int]) -> int:
        l, r = 0, len(nums) - 1
        res = 0

        if nums[r] >= nums[l]:
            return nums[l]
        
        while l < r:
            m = (l + r) // 2
            if nums[m] > nums[l]:
                l = m
                res = nums[r]
            elif nums[m] < nums[r]:
                r = m
                res = nums[r]
            elif r - l == 1:
                return min(nums[l], nums[r])
        return res
        