class Solution(object):
    def convert(self, s, numRows):
        if numRows == 1 or numRows >= len(s):
            return s

        rows = [""] * numRows
        current_row = 0
        going_down = False

        for ch in s:
            rows[current_row] += ch

            if current_row == 0 or current_row == numRows - 1:
                going_down = not going_down

            current_row += 1 if going_down else -1

        return "".join(rows)

if __name__ == "__main__":
    sol = Solution()

    # Example 1: s = "PAYPALISHIRING", numRows = 3
    print("Example 1 Output:", sol.convert("PAYPALISHIRING", 3), "(Expected: PAHNAPLSIIGYIR)")

    # Example 2: s = "PAYPALISHIRING", numRows = 4
    print("Example 2 Output:", sol.convert("PAYPALISHIRING", 4), "(Expected: PINALSIGYAHRPI)")

    # Example 3: s = "A", numRows = 1
    print("Example 3 Output:", sol.convert("A", 1), "(Expected: A)")