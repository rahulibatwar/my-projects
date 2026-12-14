from collections import deque

class TreeNode:
    def __init__(self, val: int = 0, left: 'TreeNode | None' = None, right: 'TreeNode | None' = None):
        self.val = val
        self.left = left
        self.right = right

class Solution:
    def zigzagLevelOrder(self, root: TreeNode | None) -> list[list[int]]:
        if not root:
            return []

        result = []
        queue = deque([root])
        left_to_right = True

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

            if not left_to_right:
                current_level.reverse()

            result.append(current_level)
            left_to_right = not left_to_right

        return result

if __name__ == "__main__":
    sol = Solution()

    # Example 1: [3, 9, 20, None, None, 15, 7]
    tree1 = TreeNode(
        3,
        TreeNode(9),
        TreeNode(20, TreeNode(15), TreeNode(7))
    )
    print(f"Example 1 Output: {sol.zigzagLevelOrder(tree1)}")  # Expected: [[3], [20, 9], [15, 7]]

    # Example 2: [1]
    tree2 = TreeNode(1)
    print(f"Example 2 Output: {sol.zigzagLevelOrder(tree2)}")  # Expected: [[1]]

    # Example 3: []
    print(f"Example 3 Output: {sol.zigzagLevelOrder(None)}")   # Expected: []