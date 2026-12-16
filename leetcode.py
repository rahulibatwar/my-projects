from collections import deque

class TreeNode(object):
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right

class Solution(object):
    def levelOrderBottom(self, root):
        if not root:
            return []

        result = []
        queue = deque([root])

        while queue:
            level_size = len(queue)
            current_level = []

            for _ in range(level_size):
                node = queue.popleft()
                current_level.append(node.val)

                if node.left:
                    queue.append(node.left)
                if node.right:
                    queue.append(node.right)

            result.append(current_level)

        return result[::-1]

if __name__ == "__main__":
    sol = Solution()

    # Example 1: [3, 9, 20, None, None, 15, 7]
    tree1 = TreeNode(
        3,
        TreeNode(9),
        TreeNode(20, TreeNode(15), TreeNode(7))
    )
    print("Example 1 Output:", sol.levelOrderBottom(tree1))  # Expected: [[15, 7], [9, 20], [3]]

    # Example 2: [1]
    tree2 = TreeNode(1)
    print("Example 2 Output:", sol.levelOrderBottom(tree2))  # Expected: [[1]]

    # Example 3: []
    print("Example 3 Output:", sol.levelOrderBottom(None))   # Expected: []