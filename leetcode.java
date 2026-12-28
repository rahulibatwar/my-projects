public class leetcode {
    public int myAtoi(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }

        int i = 0;
        int n = s.length();

        while (i < n && s.charAt(i) == ' ') {
            i++;
        }

        int sign = 1;
        if (i < n && (s.charAt(i) == '-' || s.charAt(i) == '+')) {
            sign = (s.charAt(i) == '-') ? -1 : 1;
            i++;
        }

        int result = 0;
        while (i < n && Character.isDigit(s.charAt(i))) {
            int digit = s.charAt(i) - '0';

            if (result > Integer.MAX_VALUE / 10 ||
               (result == Integer.MAX_VALUE / 10 && digit > 7)) {
                return (sign == 1) ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }

            result = result * 10 + digit;
            i++;
        }

        return result * sign;
    }

    public static void main(String[] args) {
        leetcode sol = new leetcode();

        // Example 1: s = "42"
        System.out.println("Example 1 Output: " + sol.myAtoi("42") + " (Expected: 42)");

        // Example 2: s = " -042"
        System.out.println("Example 2 Output: " + sol.myAtoi(" -042") + " (Expected: -42)");

        // Example 3: s = "1337c0d3"
        System.out.println("Example 3 Output: " + sol.myAtoi("1337c0d3") + " (Expected: 1337)");

        // Overflow Test: s = "-91283472332"
        System.out.println("Overflow Test Output: " + sol.myAtoi("-91283472332") + " (Expected: -2147483648)");
    }
}