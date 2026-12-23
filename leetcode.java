import java.util.*;

public class leetcode {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> charIndex = new HashMap<>();
        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            if (charIndex.containsKey(ch) && charIndex.get(ch) >= left) {
                left = charIndex.get(ch) + 1;
            }

            charIndex.put(ch, right);
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }

    public static void main(String[] args) {
        leetcode sol = new leetcode();

        // Example 1: s = "abcabcbb"
        System.out.println("Example 1 Output: " + sol.lengthOfLongestSubstring("abcabcbb") + " (Expected: 3)");

        // Example 2: s = "bbbbb"
        System.out.println("Example 2 Output: " + sol.lengthOfLongestSubstring("bbbbb") + " (Expected: 1)");

        // Example 3: s = "pwwkew"
        System.out.println("Example 3 Output: " + sol.lengthOfLongestSubstring("pwwkew") + " (Expected: 3)");
    }
}