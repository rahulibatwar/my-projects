class Solution(object):
    def isMatch(self, s, p):
        m, n = len(s), len(p)
        dp = [[False] * (n + 1) for _ in range(m + 1)]
        dp[0][0] = True

        for j in range(2, n + 1):
            if p[j - 1] == '*':
                dp[0][j] = dp[0][j - 2]

        for i in range(1, m + 1):
            for j in range(1, n + 1):
                if p[j - 1] == '.' or p[j - 1] == s[i - 1]:
                    dp[i][j] = dp[i - 1][j - 1]
                elif p[j - 1] == '*':
                    dp[i][j] = dp[i][j - 2]
                    if p[j - 2] == '.' or p[j - 2] == s[i - 1]:
                        dp[i][j] = dp[i][j] or dp[i - 1][j]

        return dp[m][n]

if __name__ == "__main__":
    sol = Solution()

    # Example 1: s = "aa", p = "a"
    print("Example 1 Output:", sol.isMatch("aa", "a"), "(Expected: False)")

    # Example 2: s = "aa", p = "a*"
    print("Example 2 Output:", sol.isMatch("aa", "a*"), "(Expected: True)")

    # Example 3: s = "ab", p = ".*"
    print("Example 3 Output:", sol.isMatch("ab", ".*"), "(Expected: True)")