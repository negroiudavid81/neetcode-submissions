class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        my_dict = {}
        for i in range(len(nums)):
            diff = target - nums[i]
            if diff in my_dict:
                return [my_dict.get(diff), i]
            if nums[i] not in my_dict:
                my_dict[nums[i]] = i
            
        