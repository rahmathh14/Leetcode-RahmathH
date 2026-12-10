// Last updated: 12/10/2026, 9:56:18 AM
1class Solution {
2    public int[] leftRightDifference(int[] nums) {
3        int t=0;
4        int diff=0;
5        int ans[]=new int[nums.length];
6        for(int i=0;i<nums.length;i++)
7        t+=nums[i];
8        int l=0;
9        for(int i=0;i<nums.length;i++){
10            int r=t-l-nums[i];
11            diff=Math.abs(l-r);
12            ans[i]=diff;
13            l=l+nums[i];
14            
15          
16        }
17     return ans;
18    }
19
20
21}