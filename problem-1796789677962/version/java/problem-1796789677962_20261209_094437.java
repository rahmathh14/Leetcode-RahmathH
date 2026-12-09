// Last updated: 12/9/2026, 9:44:37 AM
1class Solution {
2    public int search(int[] nums, int t) {
3       int l=0;
4       int r=nums.length-1;
5       int res=-1;
6
7       while(l<=r){
8        int m=(l+r)/2;
9        if(nums[m]==t){
10        return m;
11        }
12        else if(nums[m]<t)
13        l=m+1;
14        else
15        r=m-1;
16       }
17return -1;
18
19    }
20}