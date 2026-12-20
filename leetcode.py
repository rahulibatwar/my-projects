class Solution(object):
    def twoSum(self, nums, target):
        num_map = {}
        for i, num in enumerate(nums):
            complement = target - num
            if complement in num_map:
                return [num_map[complement], i]
            num_map[num] = i
        return []

if __name__ == "__main__":
    sol = Solution()

    # Example 1: nums = [2, 7, 11, 15], target = 9
    print("Example 1 Output:", sol.twoSum([2, 7, 11, 15], 9), "(Expected: [0, 1])")

    # Example 2: nums = [3, 2, 4], target = 6
    print("Example 2 Output:", sol.twoSum([3, 2, 4], 6), "(Expected: [1, 2])")

    # Example 3: nums = [3, 3], target = 6
    print("Example 3 Output:", sol.twoSum([3, 3], 6), "(Expected: [0, 1])")