#include <iostream>
#include <climits>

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
private:
    bool validate(TreeNode* node, long long minVal, long long maxVal) {
        if (node == nullptr) {
            return true;
        }

        if (node->val <= minVal || node->val >= maxVal) {
            return false;
        }

        return validate(node->left, minVal, node->val) &&
               validate(node->right, node->val, maxVal);
    }

public:
    bool isValidBST(TreeNode* root) {
        return validate(root, LLONG_MIN, LLONG_MAX);
    }
};

int main() {
    Solution sol;
    cout << boolalpha;

    // Example 1: [2, 1, 3]
    TreeNode* tree1 = new TreeNode(2, new TreeNode(1), new TreeNode(3));
    cout << "Example 1 Output: " << sol.isValidBST(tree1) << " (Expected: true)\n";[cite: 18]

    // Example 2: [5, 1, 4, null, null, 3, 6]
    TreeNode* tree2 = new TreeNode(5,
        new TreeNode(1),
        new TreeNode(4, new TreeNode(3), new TreeNode(6))
    );
    cout << "Example 2 Output: " << sol.isValidBST(tree2) << " (Expected: false)\n";[cite: 18]

    return 0;
}