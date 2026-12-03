#include <iostream>
#include <vector>

using namespace std;

class Solution {
public:
    int numTrees(int n) {
        vector<int> dp(n + 1, 0);
        dp[0] = 1;
        dp[1] = 1;

        for (int nodes = 2; nodes <= n; nodes++) {
            for (int root = 1; root <= nodes; root++) {
                int leftTrees = dp[root - 1];
                int rightTrees = dp[nodes - root];
                dp[nodes] += leftTrees * rightTrees;
            }
        }

        return dp[n];
    }
};

int main() {
    Solution sol;

    cout << "Example 1 (n = 3): " << sol.numTrees(3) << " (Expected: 5)\n";
    cout << "Example 2 (n = 1): " << sol.numTrees(1) << " (Expected: 1)\n";
    cout << "Test 3 (n = 4): " << sol.numTrees(4) << " (Expected: 14)\n";

    return 0;
}