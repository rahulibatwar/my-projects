public class leetcode {
    public boolean isPalindrome(int x) {
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }

        int reversedHalf = 0;
        while (x > reversedHalf) {
            reversedHalf = reversedHalf * 10 + (x % 10);
            x /= 10;
        }

        return x == reversedHalf || x == reversedHalf / 10;
    }

    public static void main(String[] args) {
        leetcode sol = new leetcode();

        // Example 1: x = 121
        System.out.println("Example 1 Output: " + sol.isPalindrome(121) + " (Expected: true)");

        // Example 2: x = -121
        System.out.println("Example 2 Output: " + sol.isPalindrome(-121) + " (Expected: false)");

        // Example 3: x = 10
        System.out.println("Example 3 Output: " + sol.isPalindrome(10) + " (Expected: false)");
    }
}