// Last updated: 12/9/2026, 10:21:30 PM
1class Solution {
2    public int pivotIndex(int[] nums) {
3        int t=0;
4        for(int i=0;i<nums.length;i++)
5        t+=nums[i];
6int ls=0;
7        for(int i=0;i<nums.length;i++){
8            int rs=t-ls-nums[i];
9            if(rs==ls)
10            return i;
11
12          ls=ls+nums[i];
13        }
14        return -1;
15    }
16}