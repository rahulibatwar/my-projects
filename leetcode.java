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
    public int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);

        return 1 + Math.max(leftDepth, rightDepth);
    }

    public static void main(String[] args) {
        leetcode sol = new leetcode();

        // Example 1: [3, 9, 20, null, null, 15, 7]
        TreeNode tree1 = new TreeNode(3,
            new TreeNode(9),
            new TreeNode(20, new TreeNode(15), new TreeNode(7))
        );
        System.out.println("Example 1 Output: " + sol.maxDepth(tree1) + " (Expected: 3)");

        // Example 2: [1, null, 2]
        TreeNode tree2 = new TreeNode(1, null, new TreeNode(2));
        System.out.println("Example 2 Output: " + sol.maxDepth(tree2) + " (Expected: 2)");
    }
}