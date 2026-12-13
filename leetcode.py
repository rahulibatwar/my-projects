from collections import deque
from typing import List, Optional

class TreeNode:
    def __init__(self, val: int = 0, left: Optional['TreeNode'] = None, right: Optional['TreeNode'] = None):
        self.val = val
        self.left = left
        self.right = right

class Solution:
    def levelOrder(self, root: Optional[TreeNode]) -> List[List[int]]:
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

        return result

if __name__ == "__main__":
    sol = Solution()

    # Example 1: [3, 9, 20, None, None, 15, 7]
    tree1 = TreeNode(
        3,
        TreeNode(9),
        TreeNode(20, TreeNode(15), TreeNode(7))
    )
    print(f"Example 1 Output: {sol.levelOrder(tree1)}")  # Expected: [[3], [9, 20], [15, 7]]

    # Example 2: [1]
    tree2 = TreeNode(1)
    print(f"Example 2 Output: {sol.levelOrder(tree2)}")  # Expected: [[1]]

    # Example 3: []
    print(f"Example 3 Output: {sol.levelOrder(None)}")   # Expected: []