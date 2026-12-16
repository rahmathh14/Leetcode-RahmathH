// Last updated: 12/16/2026, 11:24:31 AM
1class Solution {
2    public int reverse(int x) {
3        int ans=0;
4       
5        while(x!=0){
6           int  d=x%10;
7            if(ans>Integer.MAX_VALUE /10 || ans<Integer.MIN_VALUE /10)
8        return 0;
9            ans=ans*10+d;
10            x/=10;
11        }
12        return (int)ans;
13    }
14}