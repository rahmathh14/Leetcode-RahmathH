// Last updated: 12/9/2026, 9:24:01 PM
1class Solution {
2    public int findPeakElement(int[] nums) {
3        int l=0;
4        int r=nums.length-1;
5        while(l<r){
6            int m=l+(r-l)/2;
7            if(nums[m]>nums[m+1])
8            r=m;
9            else
10            l=m+1;}
11            return l;
12    }
13}