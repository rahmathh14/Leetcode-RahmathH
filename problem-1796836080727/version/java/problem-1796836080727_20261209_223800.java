// Last updated: 12/9/2026, 10:38:00 PM
1class Solution {
2    public int largestAltitude(int[] gain) {
3        int s=0;
4        int m=0;
5        for(int i=0;i<gain.length;i++){
6            s=s+gain[i];
7            if(s>m)
8            m=s;
9        }
10        return m;
11    }
12
13}