from collections import deque

class TreeNode(object):
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right

class Solution(object):
    def sortedArrayToBST(self, nums):
        def build(left, right):
            if left > right:
                return None

            mid = left + (right - left) // 2
            root = TreeNode(nums[mid])

            root.left = build(left, mid - 1)
            root.right = build(mid + 1, right)

            return root

        return build(0, len(nums) - 1)

def print_level_order(root):
    if not root:
        print([])
        return

    res = []
    q = deque([root])
    while q:
        curr = q.popleft()
        if curr:
            res.append(curr.val)
            q.append(curr.left)
            q.append(curr.right)
        else:
            res.append(None)

    while res and res[-1] is None:
        res.pop()

    print(res)

if __name__ == "__main__":
    sol = Solution()

    # Example 1: [-10, -3, 0, 5, 9]
    nums1 = [-10, -3, 0, 5, 9]
    print("Example 1 Output:", end=" ")
    print_level_order(sol.sortedArrayToBST(nums1))  # Expected: [0, -10, 5, None, -3, None, 9]

    # Example 2: [1, 3]
    nums2 = [1, 3]
    print("Example 2 Output:", end=" ")
    print_level_order(sol.sortedArrayToBST(nums2))  # Expected: [1, None, 3]