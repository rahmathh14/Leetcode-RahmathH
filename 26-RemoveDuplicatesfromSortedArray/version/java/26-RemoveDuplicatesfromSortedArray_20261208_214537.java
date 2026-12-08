// Last updated: 12/8/2026, 9:45:37 PM
1class Solution {
2    public int removeDuplicates(int[] nums) {
3        int c=1;
4        for(int i=1;i<nums.length;i++){
5            if(nums[i]!=nums[i-1]){
6            nums[c]=nums[i];
7            c++;
8            }
9        }
10        return c;
11    }
12}