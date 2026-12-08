// Last updated: 12/8/2026, 9:56:59 PM
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int c=0,cn=0;
4        for(int i=0;i<nums.length;i++){
5            if(nums[i]==1)
6            c++;
7            else
8            c=0;
9     if(c>cn)
10         cn=c;
11        }
12        return  cn;
13    }
14}