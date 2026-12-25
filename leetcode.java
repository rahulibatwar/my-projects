public class leetcode {
    private int expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
    }

    public String longestPalindrome(String s) {
        if (s == null || s.length() < 1) {
            return "";
        }

        int start = 0;
        int end = 0;

        for (int i = 0; i < s.length(); i++) {
            int len1 = expandAroundCenter(s, i, i);      // Odd length
            int len2 = expandAroundCenter(s, i, i + 1);  // Even length
            int maxLen = Math.max(len1, len2);

            if (maxLen > end - start + 1) {
                start = i - (maxLen - 1) / 2;
                end = i + maxLen / 2;
            }
        }

        return s.substring(start, end + 1);
    }

    public static void main(String[] args) {
        leetcode sol = new leetcode();

        // Example 1: s = "babad"
        System.out.println("Example 1 Output: " + sol.longestPalindrome("babad") + " (Expected: bab or aba)");

        // Example 2: s = "cbbd"
        System.out.println("Example 2 Output: " + sol.longestPalindrome("cbbd") + " (Expected: bb)");
    }
}