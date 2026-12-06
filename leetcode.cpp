#include <iostream>
#include <string>
#include <vector>

using namespace std;

class Solution {
public:
    bool isInterleave(string s1, string s2, string s3) {
        int m = s1.size();
        int n = s2.size();

        if (m + n != s3.size()) {
            return false;
        }

        if (n > m) {
            return isInterleave(s2, s1, s3);
        }

        vector<bool> dp(n + 1, false);
        dp[0] = true;

        for (int j = 1; j <= n; j++) {
            dp[j] = dp[j - 1] && (s2[j - 1] == s3[j - 1]);
        }

        for (int i = 1; i <= m; i++) {
            dp[0] = dp[0] && (s1[i - 1] == s3[i - 1]);

            for (int j = 1; j <= n; j++) {
                bool takeS1 = dp[j] && (s1[i - 1] == s3[i + j - 1]);
                bool takeS2 = dp[j - 1] && (s2[j - 1] == s3[i + j - 1]);
                dp[j] = takeS1 || takeS2;
            }
        }

        return dp[n];
    }
};

int main() {
    Solution sol;

    cout << boolalpha;
    cout << "Example 1 Output: " << sol.isInterleave("aabcc", "dbbca", "aadbbcbcac") << " (Expected: true)\n";[cite: 22]
    cout << "Example 2 Output: " << sol.isInterleave("aabcc", "dbbca", "aadbbbaccc") << " (Expected: false)\n";[cite: 22]
    cout << "Example 3 Output: " << sol.isInterleave("", "", "") << " (Expected: true)\n";

    return 0;
}