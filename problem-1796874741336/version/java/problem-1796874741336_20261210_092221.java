// Last updated: 12/10/2026, 9:22:21 AM
1class Solution {
2    public int sumOddLengthSubarrays(int[] arr) {
3        int t = 0;
4        for (int i = 0; i < arr.length; i++) {
5            for (int j = i; j < arr.length; j++) {
6                int l = j - i + 1;
7                if (l % 2 == 1) {
8                    int sum = 0;
9                    for (int k = i; k <= j; k++) {
10                        sum += arr[k];  
11                    }
12                    t += sum;
13                }
14            }
15
16        }
17        return t;
18    }
19}