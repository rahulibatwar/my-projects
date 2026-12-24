public class leetcode {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;
        int low = 0, high = m;

        while (low <= high) {
            int partitionX = (low + high) / 2;
            int partitionY = (m + n + 1) / 2 - partitionX;

            int maxLeftX = (partitionX == 0) ? Integer.MIN_VALUE : nums1[partitionX - 1];
            int minRightX = (partitionX == m) ? Integer.MAX_VALUE : nums1[partitionX];

            int maxLeftY = (partitionY == 0) ? Integer.MIN_VALUE : nums2[partitionY - 1];
            int minRightY = (partitionY == n) ? Integer.MAX_VALUE : nums2[partitionY];

            if (maxLeftX <= minRightY && maxLeftY <= minRightX) {
                if ((m + n) % 2 == 0) {
                    return (Math.max(maxLeftX, maxLeftY) + Math.min(minRightX, minRightY)) / 2.0;
                } else {
                    return (double) Math.max(maxLeftX, maxLeftY);
                }
            } else if (maxLeftX > minRightY) {
                high = partitionX - 1;
            } else {
                low = partitionX + 1;
            }
        }

        return 0.0;
    }

    public static void main(String[] args) {
        leetcode sol = new leetcode();

        // Example 1: nums1 = [1, 3], nums2 = [2]
        System.out.println("Example 1 Output: " + sol.findMedianSortedArrays(new int[]{1, 3}, new int[]{2}) + " (Expected: 2.0)");

        // Example 2: nums1 = [1, 2], nums2 = [3, 4]
        System.out.println("Example 2 Output: " + sol.findMedianSortedArrays(new int[]{1, 2}, new int[]{3, 4}) + " (Expected: 2.5)");
    }
}