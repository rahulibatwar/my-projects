class Solution(object):
    def isPalindrome(self, x):
        if x < 0 or (x % 10 == 0 and x != 0):
            return False

        reversed_half = 0
        while x > reversed_half:
            reversed_half = reversed_half * 10 + (x % 10)
            x //= 10

        return x == reversed_half or x == reversed_half // 10

if __name__ == "__main__":
    sol = Solution()

    # Example 1: x = 121
    print("Example 1 Output:", sol.isPalindrome(121), "(Expected: True)")

    # Example 2: x = -121
    print("Example 2 Output:", sol.isPalindrome(-121), "(Expected: False)")

    # Example 3: x = 10
    print("Example 3 Output:", sol.isPalindrome(10), "(Expected: False)")