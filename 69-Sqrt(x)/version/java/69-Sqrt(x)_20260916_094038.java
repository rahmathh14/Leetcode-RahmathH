// Last updated: 9/16/2026, 9:40:38 AM
1class Solution {
2    public int mySqrt(int x) {
3        long i=0;
4        while(i*i<=x)
5        i++;
6
7        return (int)(i-1);
8    }
9}