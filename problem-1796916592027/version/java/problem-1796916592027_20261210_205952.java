// Last updated: 12/10/2026, 8:59:52 PM
1class Solution {
2    public int maxSubArray(int[] nums) {
3        int s=0;
4        int m=nums[0];
5        for(int i=0;i<nums.length;i++){
6           s+=nums[i];
7           if(s>m)
8           m=s;
9if(s<0)
10s=0;
11
12        }
13        return m;
14    }
15}