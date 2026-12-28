class Solution(object):
    def myAtoi(self, s):
        if not s:
            return 0

        INT_MIN = -2**31
        INT_MAX = 2**31 - 1

        i = 0
        n = len(s)

        while i < n and s[i] == ' ':
            i += 1

        sign = 1
        if i < n and (s[i] == '-' or s[i] == '+'):
            sign = -1 if s[i] == '-' else 1
            i += 1

        result = 0
        while i < n and '0' <= s[i] <= '9':
            digit = ord(s[i]) - ord('0')

            if result > (INT_MAX - digit) // 10:
                return INT_MAX if sign == 1 else INT_MIN

            result = result * 10 + digit
            i += 1

        return result * sign

if __name__ == "__main__":
    sol = Solution()

    # Example 1: s = "42"
    print("Example 1 Output:", sol.myAtoi("42"), "(Expected: 42)")

    # Example 2: s = " -042"
    print("Example 2 Output:", sol.myAtoi(" -042"), "(Expected: -42)")

    # Example 3: s = "1337c0d3"
    print("Example 3 Output:", sol.myAtoi("1337c0d3"), "(Expected: 1337)")

    # Overflow Test: s = "-91283472332"
    print("Overflow Test Output:", sol.myAtoi("-91283472332"), "(Expected: -2147483648)")