#include <iostream>
#include <vector>
#include <string>

using namespace std;

class Solution {
private:
    bool isValid(const string& s, int start, int len) {
        if (len > 1 && s[start] == '0') {
            return false;
        }
        if (len == 3) {
            int val = stoi(s.substr(start, len));
            return val <= 255;
        }
        return true;
    }

    void backtrack(const string& s, int start, vector<string>& segments, vector<string>& result) {
        if (segments.size() == 4) {
            if (start == s.size()) {
                result.push_back(segments[0] + "." + segments[1] + "." + segments[2] + "." + segments[3]);
            }
            return;
        }

        int remSegments = 4 - segments.size();
        int remChars = s.size() - start;
        if (remChars < remSegments || remChars > remSegments * 3) {
            return;
        }

        for (int len = 1; len <= 3 && start + len <= s.size(); len++) {
            if (isValid(s, start, len)) {
                segments.push_back(s.substr(start, len));
                backtrack(s, start + len, segments, result);
                segments.pop_back();
            }
        }
    }

public:
    vector<string> restoreIpAddresses(string s) {
        vector<string> result;
        if (s.size() < 4 || s.size() > 12) {
            return result;
        }

        vector<string> segments;
        backtrack(s, 0, segments, result);
        return result;
    }
};

void printIPs(const vector<string>& ips) {
    cout << "[ ";
    for (size_t i = 0; i < ips.size(); i++) {
        cout << "\"" << ips[i] << "\"" << (i + 1 < ips.size() ? ", " : " ");
    }
    cout << "]\n";
}

int main() {
    Solution sol;

    cout << "Example 1 (\"25525511135\"): ";
    printIPs(sol.restoreIpAddresses("25525511135")); // Expected: [ "255.255.11.135", "255.255.111.35" ]

    cout << "Example 2 (\"0000\"): ";
    printIPs(sol.restoreIpAddresses("0000")); // Expected: [ "0.0.0.0" ]

    cout << "Example 3 (\"101023\"): ";
    printIPs(sol.restoreIpAddresses("101023")); // Expected: [ "1.0.10.23", "1.0.102.3", "10.1.0.23", "10.10.2.3", "101.0.2.3" ]

    return 0;
}