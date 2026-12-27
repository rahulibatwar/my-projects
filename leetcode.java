public class leetcode {
    public int reverse(int x) {
        int rev = 0;

        while (x != 0) {
            int digit = x % 10;
            x /= 10;

            if (rev > Integer.MAX_VALUE / 10 || (rev == Integer.MAX_VALUE / 10 && digit > 7)) {
                return 0;
            }
            if (rev < Integer.MIN_VALUE / 10 || (rev == Integer.MIN_VALUE / 10 && digit < -8)) {
                return 0;
            }

            rev = rev * 10 + digit;
        }

        return rev;
    }

    public static void main(String[] args) {
        leetcode sol = new leetcode();

        // Example 1: x = 123
        System.out.println("Example 1 Output: " + sol.reverse(123) + " (Expected: 321)");

        // Example 2: x = -123
        System.out.println("Example 2 Output: " + sol.reverse(-123) + " (Expected: -321)");

        // Example 3: x = 120
        System.out.println("Example 3 Output: " + sol.reverse(120) + " (Expected: 21)");

        // Overflow Test: x = 1534236469
        System.out.println("Overflow Test Output: " + sol.reverse(1534236469) + " (Expected: 0)");
    }
}