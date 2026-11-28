class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        longs = 1
        nums.sort()
        curr = 1
        if len(nums) == 0:
            return 0

        for i in range(len(nums)-1):
            if nums[i] == nums[i+1]:
                continue
            elif nums[i] + 1 == nums[i+1]:
                curr +=1
            else:
                longs = max(longs,curr)
                curr = 1
            longs = max(longs,curr)
        return longs