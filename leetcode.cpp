#include <iostream>
#include <vector>
#include <unordered_map>
#include <queue>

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
    TreeNode* build(const vector<int>& preorder, int preStart, int preEnd,
                    const vector<int>& inorder, int inStart, int inEnd,
                    unordered_map<int, int>& inMap) {
        if (preStart > preEnd || inStart > inEnd) {
            return nullptr;
        }

        int rootVal = preorder[preStart];
        TreeNode* root = new TreeNode(rootVal);

        int inRoot = inMap[rootVal];
        int leftSize = inRoot - inStart;

        root->left = build(preorder, preStart + 1, preStart + leftSize,
                           inorder, inStart, inRoot - 1, inMap);

        root->right = build(preorder, preStart + leftSize + 1, preEnd,
                            inorder, inRoot + 1, inEnd, inMap);

        return root;
    }

public:
    TreeNode* buildTree(vector<int>& preorder, vector<int>& inorder) {
        unordered_map<int, int> inMap;
        int n = inorder.size();
        for (int i = 0; i < n; i++) {
            inMap[inorder[i]] = i;
        }

        return build(preorder, 0, n - 1, inorder, 0, n - 1, inMap);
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

    vector<int> preorder1 = {3, 9, 20, 15, 7};
    vector<int> inorder1 = {9, 3, 15, 20, 7};
    TreeNode* tree1 = sol.buildTree(preorder1, inorder1);
    cout << "Example 1 Output: ";
    printLevelOrder(tree1); // Expected: [ 3, 9, 20, null, null, 15, 7 ]

    vector<int> preorder2 = {-1};
    vector<int> inorder2 = {-1};
    TreeNode* tree2 = sol.buildTree(preorder2, inorder2);
    cout << "Example 2 Output: ";
    printLevelOrder(tree2); // Expected: [ -1 ]

    return 0;
}