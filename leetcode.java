public class leetcode {
    public String convert(String s, int numRows) {
        if (numRows == 1 || numRows >= s.length()) {
            return s;
        }

        StringBuilder[] rows = new StringBuilder[numRows];
        for (int i = 0; i < numRows; i++) {
            rows[i] = new StringBuilder();
        }

        int currentRow = 0;
        boolean goingDown = false;

        for (char c : s.toCharArray()) {
            rows[currentRow].append(c);

            if (currentRow == 0 || currentRow == numRows - 1) {
                goingDown = !goingDown;
            }

            currentRow += goingDown ? 1 : -1;
        }

        StringBuilder result = new StringBuilder();
        for (StringBuilder row : rows) {
            result.append(row);
        }

        return result.toString();
    }

    public static void main(String[] args) {
        leetcode sol = new leetcode();

        // Example 1: s = "PAYPALISHIRING", numRows = 3
        System.out.println("Example 1 Output: " + sol.convert("PAYPALISHIRING", 3) + " (Expected: PAHNAPLSIIGYIR)");

        // Example 2: s = "PAYPALISHIRING", numRows = 4
        System.out.println("Example 2 Output: " + sol.convert("PAYPALISHIRING", 4) + " (Expected: PINALSIGYAHRPI)");

        // Example 3: s = "A", numRows = 1
        System.out.println("Example 3 Output: " + sol.convert("A", 1) + " (Expected: A)");
    }
}