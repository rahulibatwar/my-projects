from collections import deque

class ListNode(object):
    def __init__(self, val=0, next=None):
        self.val = val
        self.next = next

class TreeNode(object):
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right

class Solution(object):
    def sortedListToBST(self, head):
        if not head:
            return None
        if not head.next:
            return TreeNode(head.val)

        prev = None
        slow = head
        fast = head

        while fast and fast.next:
            prev = slow
            slow = slow.next
            fast = fast.next.next

        if prev:
            prev.next = None

        root = TreeNode(slow.val)
        root.left = self.sortedListToBST(head)
        root.right = self.sortedListToBST(slow.next)

        return root

def build_linked_list(values):
    if not values:
        return None
    head = ListNode(values[0])
    curr = head
    for val in values[1:]:
        curr.next = ListNode(val)
        curr = curr.next
    return head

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
    head1 = build_linked_list([-10, -3, 0, 5, 9])
    print("Example 1 Output:", end=" ")
    print_level_order(sol.sortedListToBST(head1))  # Expected: [0, -3, 9, -10, None, 5]

    # Example 2: []
    head2 = build_linked_list([])
    print("Example 2 Output:", end=" ")
    print_level_order(sol.sortedListToBST(head2))  # Expected: []