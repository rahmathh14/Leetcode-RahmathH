// Last updated: 12/10/2026, 9:21:27 PM
1class Solution {
2    public int climbStairs(int n) {
3        int a=1;
4        int b=2;
5        int c=0;
6       if(n==1)
7       return 1;
8       if(n==2)
9       return 2;
10       for(int i=3;i<=n;i++){
11         c=a+b;
12        a=b;
13        b=c;
14
15       }
16       return b;
17    }
18}