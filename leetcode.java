import java.util.*;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

public class leetcode {
    private TreeNode buildBST(int[] nums, int left, int right) {
        if (left > right) {
            return null;
        }

        int mid = left + (right - left) / 2;
        TreeNode root = new TreeNode(nums[mid]);

        root.left = buildBST(nums, left, mid - 1);
        root.right = buildBST(nums, mid + 1, right);

        return root;
    }

    public TreeNode sortedArrayToBST(int[] nums) {
        return buildBST(nums, 0, nums.length - 1);
    }

    private static void printLevelOrder(TreeNode root) {
        if (root == null) {
            System.out.println("[]");
            return;
        }
        List<String> res = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while (!q.isEmpty()) {
            TreeNode curr = q.poll();
            if (curr != null) {
                res.add(String.valueOf(curr.val));
                q.offer(curr.left);
                q.offer(curr.right);
            } else {
                res.add("null");
            }
        }

        while (!res.isEmpty() && res.get(res.size() - 1).equals("null")) {
            res.remove(res.size() - 1);
        }

        System.out.println(res);
    }

    public static void main(String[] args) {
        leetcode sol = new leetcode();

        // Example 1: [-10, -3, 0, 5, 9]
        int[] nums1 = {-10, -3, 0, 5, 9};
        System.out.print("Example 1 Output: ");
        printLevelOrder(sol.sortedArrayToBST(nums1)); // Expected: [0, -10, 5, null, -3, null, 9]

        // Example 2: [1, 3]
        int[] nums2 = {1, 3};
        System.out.print("Example 2 Output: ");
        printLevelOrder(sol.sortedArrayToBST(nums2)); // Expected: [1, null, 3]
    }
}