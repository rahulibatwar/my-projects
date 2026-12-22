class ListNode {
    int val;
    ListNode next;

    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

public class leetcode {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {
            int val1 = (l1 != null) ? l1.val : 0;
            int val2 = (l2 != null) ? l2.val : 0;

            int sum = val1 + val2 + carry;
            carry = sum / 10;

            current.next = new ListNode(sum % 10);
            current = current.next;

            if (l1 != null) l1 = l1.next;
            if (l2 != null) l2 = l2.next;
        }

        return dummy.next;
    }

    private static ListNode buildList(int[] values) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        for (int v : values) {
            curr.next = new ListNode(v);
            curr = curr.next;
        }
        return dummy.next;
    }

    private static void printList(ListNode head) {
        System.out.print("[");
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(", ");
            head = head.next;
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        leetcode sol = new leetcode();

        // Example 1: l1 = [2, 4, 3], l2 = [5, 6, 4]
        System.out.print("Example 1 Output: ");
        printList(sol.addTwoNumbers(buildList(new int[]{2, 4, 3}), buildList(new int[]{5, 6, 4}))); // Expected: [7, 0, 8]

        // Example 2: l1 = [0], l2 = [0]
        System.out.print("Example 2 Output: ");
        printList(sol.addTwoNumbers(buildList(new int[]{0}), buildList(new int[]{0}))); // Expected: [0]

        // Example 3: l1 = [9, 9, 9, 9, 9, 9, 9], l2 = [9, 9, 9, 9]
        System.out.print("Example 3 Output: ");
        printList(sol.addTwoNumbers(buildList(new int[]{9, 9, 9, 9, 9, 9, 9}), buildList(new int[]{9, 9, 9, 9}))); // Expected: [8, 9, 9, 9, 0, 0, 0, 1]
    }
}