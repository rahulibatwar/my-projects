from typing import Optional

class TreeNode:
    def __init__(self, val: int = 0, left: Optional['TreeNode'] = None, right: Optional['TreeNode'] = None):
        self.val = val
        self.left = left
        self.right = right

class Solution:
    def maxDepth(self, root: Optional[TreeNode]) -> int:
        if not root:
            return 0

        left_depth = self.maxDepth(root.left)
        right_depth = self.maxDepth(root.right)

        return 1 + max(left_depth, right_depth)

if __name__ == "__main__":
    sol = Solution()

    # Example 1: [3, 9, 20, None, None, 15, 7]
    tree1 = TreeNode(
        3,
        TreeNode(9),
        TreeNode(20, TreeNode(15), TreeNode(7))
    )
    print(f"Example 1 Output: {sol.maxDepth(tree1)} (Expected: 3)")

    # Example 2: [1, None, 2]
    tree2 = TreeNode(1, None, TreeNode(2))
    print(f"Example 2 Output: {sol.maxDepth(tree2)} (Expected: 2)")