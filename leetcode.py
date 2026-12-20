from collections import deque

class TreeNode(object):
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right

class Solution(object):
    def minDepth(self, root):
        if not root:
            return 0

        queue = deque([(root, 1)])

        while queue:
            node, depth = queue.popleft()

            if not node.left and not node.right:
                return depth

            if node.left:
                queue.append((node.left, depth + 1))
            if node.right:
                queue.append((node.right, depth + 1))

        return 0

if __name__ == "__main__":
    sol = Solution()

    # Example 1: [3, 9, 20, None, None, 15, 7]
    tree1 = TreeNode(
        3,
        TreeNode(9),
        TreeNode(20, TreeNode(15), TreeNode(7))
    )
    print("Example 1 Output:", sol.minDepth(tree1), "(Expected: 2)")

    # Example 2: [2, None, 3, None, 4, None, 5, None, 6]
    tree2 = TreeNode(
        2,
        None,
        TreeNode(3, None, TreeNode(4, None, TreeNode(5, None, TreeNode(6))))
    )
    print("Example 2 Output:", sol.minDepth(tree2), "(Expected: 5)")