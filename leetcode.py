class Solution(object):
    def maxArea(self, height):
        left = 0
        right = len(height) - 1
        max_area = 0

        while left < right:
            width = right - left
            min_height = min(height[left], height[right])
            current_area = width * min_height

            if current_area > max_area:
                max_area = current_area

            if height[left] < height[right]:
                left += 1
            else:
                right -= 1

        return max_area

if __name__ == "__main__":
    sol = Solution()

    # Example 1: height = [1, 8, 6, 2, 5, 4, 8, 3, 7]
    print("Example 1 Output:", sol.maxArea([1, 8, 6, 2, 5, 4, 8, 3, 7]), "(Expected: 49)")

    # Example 2: height = [1, 1]
    print("Example 2 Output:", sol.maxArea([1, 1]), "(Expected: 1)")