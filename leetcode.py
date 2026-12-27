class Solution(object):
    def reverse(self, x):
        INT_MIN = -2**31
        INT_MAX = 2**31 - 1

        sign = -1 if x < 0 else 1
        x = abs(x)
        rev = 0

        while x != 0:
            digit = x % 10
            x //= 10

            if rev > (INT_MAX - digit) // 10:
                return 0

            rev = rev * 10 + digit

        rev *= sign
        if rev < INT_MIN or rev > INT_MAX:
            return 0

        return rev

if __name__ == "__main__":
    sol = Solution()

    # Example 1: x = 123
    print("Example 1 Output:", sol.reverse(123), "(Expected: 321)")

    # Example 2: x = -123
    print("Example 2 Output:", sol.reverse(-123), "(Expected: -321)")

    # Example 3: x = 120
    print("Example 3 Output:", sol.reverse(120), "(Expected: 21)")

    # Overflow Test: x = 1534236469
    print("Overflow Test Output:", sol.reverse(1534236469), "(Expected: 0)")