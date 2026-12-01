class Solution {
public:
    bool isPowerOfThree(int n) {
        long ans = 1;
        while (n >= ans) {
            if (n == ans) {
                return true;
            }
            ans = 3 * ans;
        }
        return false;
    }
};