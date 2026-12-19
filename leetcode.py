class TreeNode(object):
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right

class Solution(object):
    def isBalanced(self, root):
        def check_height(node):
            if not node:
                return 0

            left_height = check_height(node.left)
            if left_height == -1:
                return -1

            right_height = check_height(node.right)
            if right_height == -1:
                return -1

            if abs(left_height - right_height) > 1:
                return -1

            return 1 + max(left_height, right_height)

        return check_height(root) != -1

if __name__ == "__main__":
    sol = Solution()

    # Example 1: [3, 9, 20, None, None, 15, 7]
    tree1 = TreeNode(
        3,
        TreeNode(9),
        TreeNode(20, TreeNode(15), TreeNode(7))
    )
    print("Example 1 Output:", sol.isBalanced(tree1), "(Expected: True)")

    # Example 2: [1, 2, 2, 3, 3, None, None, 4, 4]
    tree2 = TreeNode(
        1,
        TreeNode(
            2,
            TreeNode(3, TreeNode(4), TreeNode(4)),
            TreeNode(3)
        ),
        TreeNode(2)
    )
    print("Example 2 Output:", sol.isBalanced(tree2), "(Expected: False)")