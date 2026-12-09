// Last updated: 12/9/2026, 11:45:34 AM
1class Solution {
2    public int[] searchRange(int[] nums, int t) {
3       int res= first(nums,t);
4        int res1=last(nums,t);
5         return new int[]{res, res1};
6    }
7        public int first(int[] nums, int t){
8            int l=0;
9            int r=nums.length-1;
10            int res=-1;
11            while(l<=r){
12                int m = l + (r - l) / 2;
13                if(nums[m]==t){
14                    res=m;
15                    r=m-1;
16                }
17                else if(nums[m]<t)
18                    l=m+1;
19                else
20                
21            r=m-1;
22            }
23            return res;
24        }
25        public int last(int[] nums,int t){
26            int l=0;
27            int r=nums.length-1;
28            int res=-1;
29            while(l<=r){
30                int m = l + (r - l) / 2;
31                if(nums[m]==t){
32                res=m;
33                l=m+1;}
34                else if(nums[m]<t)
35                    l=m+1;
36                   else 
37                  
38                   r=m-1;
39            }
40            return res;
41        }
42      
43}