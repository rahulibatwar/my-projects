#include <iostream>
#include <vector>

using namespace std;

class Solution {
public:
    vector<int> grayCode(int n) {
        int total = 1 << n;
        vector<int> result;
        result.reserve(total);

        for (int i = 0; i < total; i++) {
            result.push_back(i ^ (i >> 1));
        }

        return result;
    }
};

void printSequence(const vector<int>& seq) {
    cout << "[ ";
    for (size_t i = 0; i < seq.size(); i++) {
        cout << seq[i] << (i + 1 < seq.size() ? ", " : " ");
    }
    cout << "]\n";
}

int main() {
    Solution sol;

    cout << "Example 1 (n = 2): ";
    printSequence(sol.grayCode(2)); // Expected: [ 0, 1, 3, 2 ]

    cout << "Example 2 (n = 1): ";
    printSequence(sol.grayCode(1)); // Expected: [ 0, 1 ]

    cout << "Test 3 (n = 3): ";
    printSequence(sol.grayCode(3)); // Expected: [ 0, 1, 3, 2, 6, 7, 5, 4 ]

    return 0;
}