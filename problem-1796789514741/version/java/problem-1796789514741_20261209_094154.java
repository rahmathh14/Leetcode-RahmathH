// Last updated: 12/9/2026, 9:41:54 AM
1class Solution {
2    public int search(int[] nums, int target) {
3        int n=nums.length;
4        int flag=0;
5        int low=0;
6        int high=n-1;
7        int i,j;
8      while(low<=high)
9             {
10                int mid=(low+high)/2;
11            if(nums[mid]==target)
12               { flag=0;
13             return mid;}
14             else if(nums[mid]<target)
15             low=mid+1;
16             else
17             high=mid-1;
18        }
19        return -1;
20    }
21}