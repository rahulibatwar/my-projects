class Solution(object):
    def longestPalindrome(self, s):
        if not s or len(s) < 1:
            return ""

        start = 0
        end = 0

        def expand_around_center(left, right):
            while left >= 0 and right < len(s) and s[left] == s[right]:
                left -= 1
                right += 1
            return right - left - 1

        for i in range(len(s)):
            len1 = expand_around_center(i, i)      # Odd length
            len2 = expand_around_center(i, i + 1)  # Even length
            max_len = max(len1, len2)

            if max_len > end - start + 1:
                start = i - (max_len - 1) // 2
                end = i + max_len // 2

        return s[start:end + 1]

if __name__ == "__main__":
    sol = Solution()

    # Example 1: s = "babad"
    print("Example 1 Output:", sol.longestPalindrome("babad"), "(Expected: bab or aba)")

    # Example 2: s = "cbbd"
    print("Example 2 Output:", sol.longestPalindrome("cbbd"), "(Expected: bb)")