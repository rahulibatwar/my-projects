import java.util.*;

public class leetcode {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> numMap = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (numMap.containsKey(complement)) {
                return new int[]{numMap.get(complement), i};
            }
            numMap.put(nums[i], i);
        }

        return new int[]{};
    }

    public static void main(String[] args) {
        leetcode sol = new leetcode();

        // Example 1: nums = [2, 7, 11, 15], target = 9
        System.out.println("Example 1 Output: " + Arrays.toString(sol.twoSum(new int[]{2, 7, 11, 15}, 9)) + " (Expected: [0, 1])");

        // Example 2: nums = [3, 2, 4], target = 6
        System.out.println("Example 2 Output: " + Arrays.toString(sol.twoSum(new int[]{3, 2, 4}, 6)) + " (Expected: [1, 2])");

        // Example 3: nums = [3, 3], target = 6
        System.out.println("Example 3 Output: " + Arrays.toString(sol.twoSum(new int[]{3, 3}, 6)) + " (Expected: [0, 1])");
    }
}