public class leetcode {
    public String intToRoman(int num) {
        int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] symbols = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < values.length && num > 0; i++) {
            while (num >= values[i]) {
                num -= values[i];
                result.append(symbols[i]);
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        leetcode sol = new leetcode();

        // Example 1: num = 3749
        System.out.println("Example 1 Output: " + sol.intToRoman(3749) + " (Expected: MMMDCCXLIX)");

        // Example 2: num = 58
        System.out.println("Example 2 Output: " + sol.intToRoman(58) + " (Expected: LVIII)");

        // Example 3: num = 1994
        System.out.println("Example 3 Output: " + sol.intToRoman(1994) + " (Expected: MCMXCIV)");
    }
}