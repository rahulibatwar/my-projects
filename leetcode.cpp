#include <iostream>
#include <vector>

using namespace std;

struct ListNode {
    int val;
    ListNode *next;
    ListNode() : val(0), next(nullptr) {}
    ListNode(int x) : val(x), next(nullptr) {}
    ListNode(int x, ListNode *next) : val(x), next(next) {}
};

class Solution {
public:
    ListNode* partition(ListNode* head, int x) {
        ListNode* smallDummy = new ListNode(0);
        ListNode* largeDummy = new ListNode(0);

        ListNode* small = smallDummy;
        ListNode* large = largeDummy;

        ListNode* curr = head;
        while (curr != nullptr) {
            if (curr->val < x) {
                small->next = curr;
                small = small->next;
            } else {
                large->next = curr;
                large = large->next;
            }
            curr = curr->next;
        }

        large->next = nullptr;
        small->next = largeDummy->next;

        ListNode* newHead = smallDummy->next;
        delete smallDummy;
        delete largeDummy;

        return newHead;
    }
};

ListNode* createList(const vector<int>& vals) {
    if (vals.empty()) return nullptr;
    ListNode* head = new ListNode(vals[0]);
    ListNode* curr = head;
    for (size_t i = 1; i < vals.size(); i++) {
        curr->next = new ListNode(vals[i]);
        curr = curr->next;
    }
    return head;
}

void printList(ListNode* head) {
    cout << "[ ";
    while (head != nullptr) {
        cout << head->val << " ";
        head = head->next;
    }
    cout << "]\n";
}

int main() {
    Solution sol;

    ListNode* list1 = createList({1, 4, 3, 2, 5, 2});
    cout << "Example 1 Output: ";
    printList(sol.partition(list1, 3)); // Expected: [ 1 2 2 4 3 5 ]

    ListNode* list2 = createList({2, 1});
    cout << "Example 2 Output: ";
    printList(sol.partition(list2, 2)); // Expected: [ 1 2 ]

    return 0;
}