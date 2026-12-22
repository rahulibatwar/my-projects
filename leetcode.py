class ListNode(object):
    def __init__(self, val=0, next=None):
        self.val = val
        self.next = next

class Solution(object):
    def addTwoNumbers(self, l1, l2):
        dummy = ListNode(0)
        current = dummy
        carry = 0

        while l1 or l2 or carry:
            val1 = l1.val if l1 else 0
            val2 = l2.val if l2 else 0

            total = val1 + val2 + carry
            carry = total // 10

            current.next = ListNode(total % 10)
            current = current.next

            if l1:
                l1 = l1.next
            if l2:
                l2 = l2.next

        return dummy.next

def build_list(values):
    dummy = ListNode(0)
    curr = dummy
    for v in values:
        curr.next = ListNode(v)
        curr = curr.next
    return dummy.next

def print_list(head):
    res = []
    while head:
        res.append(head.val)
        head = head.next
    print(res)

if __name__ == "__main__":
    sol = Solution()

    # Example 1: l1 = [2, 4, 3], l2 = [5, 6, 4]
    print("Example 1 Output:", end=" ")
    print_list(sol.addTwoNumbers(build_list([2, 4, 3]), build_list([5, 6, 4])))  # Expected: [7, 0, 8]

    # Example 2: l1 = [0], l2 = [0]
    print("Example 2 Output:", end=" ")
    print_list(sol.addTwoNumbers(build_list([0]), build_list([0])))  # Expected: [0]

    # Example 3: l1 = [9, 9, 9, 9, 9, 9, 9], l2 = [9, 9, 9, 9]
    print("Example 3 Output:", end=" ")
    print_list(sol.addTwoNumbers(build_list([9, 9, 9, 9, 9, 9, 9]), build_list([9, 9, 9, 9])))  # Expected: [8, 9, 9, 9, 0, 0, 0, 1]