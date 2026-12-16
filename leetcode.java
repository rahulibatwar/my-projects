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
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        LinkedList<List<Integer>> result = new LinkedList<>();
        if (root == null) {
            return result;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> currentLevel = new ArrayList<>(levelSize);

            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                currentLevel.add(node.val);

                if (node.left != null) {
                    queue.offer(node.left);
                }
                if (node.right != null) {
                    queue.offer(node.right);
                }
            }

            result.addFirst(currentLevel);
        }

        return result;
    }

    public static void main(String[] args) {
        leetcode sol = new leetcode();

        // Example 1: [3, 9, 20, null, null, 15, 7]
        TreeNode tree1 = new TreeNode(3,
            new TreeNode(9),
            new TreeNode(20, new TreeNode(15), new TreeNode(7))
        );
        System.out.println("Example 1 Output: " + sol.levelOrderBottom(tree1)); // Expected: [[15, 7], [9, 20], [3]]

        // Example 2: [1]
        TreeNode tree2 = new TreeNode(1);
        System.out.println("Example 2 Output: " + sol.levelOrderBottom(tree2)); // Expected: [[1]]

        // Example 3: []
        System.out.println("Example 3 Output: " + sol.levelOrderBottom(null));  // Expected: []
    }
}