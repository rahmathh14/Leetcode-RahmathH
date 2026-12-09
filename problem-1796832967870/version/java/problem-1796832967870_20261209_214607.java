// Last updated: 12/9/2026, 9:46:07 PM
1class Solution {
2    public int[] runningSum(int[] nums) {
3        int s=0;
4        int res[]=new int[nums.length];
5        for(int i=0;i<nums.length;i++){
6            s+=nums[i];;
7            res[i]=s;
8        }
9        return res;
10    }
11}