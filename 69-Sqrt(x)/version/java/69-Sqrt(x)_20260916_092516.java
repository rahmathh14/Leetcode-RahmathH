// Last updated: 9/16/2026, 9:25:16 AM
1class Solution {
2    public int mySqrt(int x) {
3
4        int ans = 0;
5
6        for (int i = 1; i <= x; i++) {
7            if (i <= x / i) {
8                ans = i;
9            } else {
10                break;
11            }
12        }
13
14        return ans;
15    }
16}