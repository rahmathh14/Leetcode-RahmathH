// Last updated: 12/10/2026, 10:04:20 PM
1class Solution {
2    public void moveZeroes(int[] nums) {
3        int z=0;
4        for(int i=0;i<nums.length;i++){
5            if(nums[i]!=0){
6            nums[z]=nums[i];
7            z++;}
8        }
9        for(int i=z;i<nums.length;i++)
10        nums[i]=0;
11    }
12}