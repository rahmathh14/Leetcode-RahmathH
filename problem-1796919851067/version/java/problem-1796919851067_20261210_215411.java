// Last updated: 12/10/2026, 9:54:11 PM
1class Solution {
2    public int maxProfit(int[] p) {
3        int m=0;
4        int mi=p[0];
5        for(int i=1;i<p.length;i++){
6
7            int pr=p[i]-mi;
8            m=Math.max(m,pr);
9            mi=Math.min(mi,p[i]);
10        }
11        return m;
12    }
13}