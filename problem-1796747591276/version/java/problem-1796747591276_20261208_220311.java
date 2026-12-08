// Last updated: 12/8/2026, 10:03:11 PM
1class Solution {
2    public int searchInsert(int[] nums, int t) {
3        for(int i=0;i<nums.length;i++){
4            if(nums[i]==t)
5            return i;
6            if(nums[i]>t)
7            return i;
8        }
9        return nums.length;
10    }
11}