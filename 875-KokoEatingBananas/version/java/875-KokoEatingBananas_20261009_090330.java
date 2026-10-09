// Last updated: 10/9/2026, 9:03:30 AM
1
2class Solution {
3    public int minEatingSpeed(int[] piles, int h) {
4        int low = 1;
5        int high = 0;
6
7        for (int pile : piles) {
8            high = Math.max(high, pile);
9        }
10
11        while (low < high) {
12            int mid = low + (high - low) / 2;
13            long hours = 0;
14
15            for (int pile : piles) {
16                hours += (pile + (long) mid - 1) / mid;
17            }
18
19            if (hours <= h) {
20                high = mid;
21            } else {
22                low = mid + 1;
23            }
24        }
25
26        return low;
27    }
28}
29