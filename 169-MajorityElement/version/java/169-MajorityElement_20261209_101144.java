// Last updated: 12/9/2026, 10:11:44 AM
1class Solution {
2    public int majorityElement(int[] nums) {
3        int c=0,cc=nums[0];
4        int n=nums.length;
5        for(int i=0;i<nums.length;i++){
6          if(c==0){
7            cc=nums[i];
8          }
9            if(cc==nums[i])
10            c++;
11          
12           else{
13           c--;}
14          
15        }
16         
17                return cc;
18    }
19}