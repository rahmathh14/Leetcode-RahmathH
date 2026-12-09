// Last updated: 12/9/2026, 11:08:49 AM
1class Solution {
2    public int search(int[] nums, int t ){
3        int l=0;
4        int r=nums.length-1;
5      while(l<=r){
6        int m=l+(r-l)/2;
7        if(nums[m]==t)
8        return m;
9        else if(nums[l]<=nums[m]){
10
11            if(nums[l]<=t&&t<nums[m])
12            r=m-1;
13            else
14            l=m+1;
15        }
16        else{
17        if(nums[m]<t&&t<=nums[r])
18        l=m+1;
19        else
20        r=m-1;}
21      }
22return -1;
23    }
24}