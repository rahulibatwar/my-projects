#include <iostream>
#include <vector>
#include <queue>
#include <string>
#include <utility>

using namespace std;

struct TreeNode {
    int val;
    TreeNode *left;
    TreeNode *right;
    TreeNode() : val(0), left(nullptr), right(nullptr) {}
    TreeNode(int x) : val(x), left(nullptr), right(nullptr) {}
    TreeNode(int x, TreeNode *left, TreeNode *right) : val(x), left(left), right(right) {}
};

class Solution {
public:
    void recoverTree(TreeNode* root) {
        TreeNode* first = nullptr;
        TreeNode* second = nullptr;
        TreeNode* prev = nullptr;
        TreeNode* curr = root;

        while (curr != nullptr) {
            if (curr->left == nullptr) {
                if (prev != nullptr && prev->val > curr->val) {
                    if (first == nullptr) first = prev;
                    second = curr;
                }
                prev = curr;
                curr = curr->right;
            } else {
                TreeNode* pred = curr->left;
                while (pred->right != nullptr && pred->right != curr) {
                    pred = pred->right;
                }

                if (pred->right == nullptr) {
                    pred->right = curr;
                    curr = curr->left;
                } else {
                    pred->right = nullptr;
                    if (prev != nullptr && prev->val > curr->val) {
                        if (first == nullptr) first = prev;
                        second = curr;
                    }
                    prev = curr;
                    curr = curr->right;
                }
            }
        }

        if (first != nullptr && second != nullptr) {
            swap(first->val, second->val);
        }
    }
};

void printLevelOrder(TreeNode* root) {
    if (!root) {
        cout << "[]\n";
        return;
    }
    vector<string> res;
    queue<TreeNode*> q;
    q.push(root);

    while (!q.empty()) {
        TreeNode* curr = q.front();
        q.pop();
        if (curr) {
            res.push_back(to_string(curr->val));
            q.push(curr->left);
            q.push(curr->right);
        } else {
            res.push_back("null");
        }
    }

    while (!res.empty() && res.back() == "null") {
        res.pop_back();
    }

    cout << "[ ";
    for (size_t i = 0; i < res.size(); i++) {
        cout << res[i] << (i + 1 < res.size() ? ", " : " ");
    }
    cout << "]\n";
}

int main() {
    Solution sol;

    // Example 1: [1, 3, null, null, 2]
    TreeNode* tree1 = new TreeNode(1, new TreeNode(3, nullptr, new TreeNode(2)), nullptr);
    sol.recoverTree(tree1);
    cout << "Example 1 Output: ";
    printLevelOrder(tree1); // Expected: [ 3, 1, null, null, 2 ]

    // Example 2: [3, 1, 4, null, null, 2]
    TreeNode* tree2 = new TreeNode(3, new TreeNode(1), new TreeNode(4, new TreeNode(2), nullptr));
    sol.recoverTree(tree2);
    cout << "Example 2 Output: ";
    printLevelOrder(tree2); // Expected: [ 2, 1, 4, null, null, 3 ]

    return 0;
}