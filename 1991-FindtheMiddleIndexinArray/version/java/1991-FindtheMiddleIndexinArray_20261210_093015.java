// Last updated: 12/10/2026, 9:30:15 AM
1class Solution {
2    public int findMiddleIndex(int[] nums) {
3        int t=0;
4        int l=0;
5        for(int i=0;i<nums.length;i++){
6            t+=nums[i];
7        }
8        for(int i=0;i<nums.length;i++){
9            int r=t-l-nums[i];
10            if(r==l)
11            return i;
12          l=l+nums[i];
13        }
14        return -1;
15    }
16}