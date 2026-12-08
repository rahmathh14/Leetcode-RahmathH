// Last updated: 12/8/2026, 10:09:46 PM
1class Solution {
2    public int missingNumber(int[] nums) {
3       int n=nums.length;
4       int sum=0;
5       for(int i=0;i<n;i++)
6       sum+=nums[i]; 
7      int s=n*(n+1)/2;
8      int a=s-sum;
9      return a;
10    }
11}