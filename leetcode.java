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
    public int minDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int depth = 1;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();

            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();

                if (node.left == null && node.right == null) {
                    return depth;
                }

                if (node.left != null) {
                    queue.offer(node.left);
                }
                if (node.right != null) {
                    queue.offer(node.right);
                }
            }

            depth++;
        }

        return 0;
    }

    public static void main(String[] args) {
        leetcode sol = new leetcode();

        // Example 1: [3, 9, 20, null, null, 15, 7]
        TreeNode tree1 = new TreeNode(3,
            new TreeNode(9),
            new TreeNode(20, new TreeNode(15), new TreeNode(7))
        );
        System.out.println("Example 1 Output: " + sol.minDepth(tree1) + " (Expected: 2)");

        // Example 2: [2, null, 3, null, 4, null, 5, null, 6]
        TreeNode tree2 = new TreeNode(2,
            null,
            new TreeNode(3, null, new TreeNode(4, null, new TreeNode(5, null, new TreeNode(6))))
        );
        System.out.println("Example 2 Output: " + sol.minDepth(tree2) + " (Expected: 5)");
    }
}