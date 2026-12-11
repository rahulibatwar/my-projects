#include <iostream>
#include <vector>
#include <queue>
#include <string>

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
    TreeNode* buildBST(const vector<int>& nums, int left, int right) {
        if (left > right) {
            return nullptr;
        }

        int mid = left + (right - left) / 2;
        TreeNode* root = new TreeNode(nums[mid]);

        root->left = buildBST(nums, left, mid - 1);
        root->right = buildBST(nums, mid + 1, right);

        return root;
    }

public:
    TreeNode* sortedArrayToBST(vector<int>& nums) {
        return buildBST(nums, 0, nums.size() - 1);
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

    vector<int> nums1 = {-10, -3, 0, 5, 9};
    TreeNode* tree1 = sol.sortedArrayToBST(nums1);
    cout << "Example 1 Output: ";
    printLevelOrder(tree1); // Expected: [ 0, -10, 5, null, -3, null, 9 ]

    vector<int> nums2 = {1, 3};
    TreeNode* tree2 = sol.sortedArrayToBST(nums2);
    cout << "Example 2 Output: ";
    printLevelOrder(tree2); // Expected: [ 1, null, 3 ]

    return 0;
}