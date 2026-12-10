// Last updated: 12/10/2026, 8:56:21 PM
1import java.util.*;
2
3class Solution {
4    public int subarraySum(int[] nums, int k) {
5                   int t=0;
6                   for(int i=0;i<nums.length;i++){
7                    int sum=0;
8                    for(int j=i;j<nums.length;j++){
9                        sum+=nums[j];
10                        if(sum==k)
11                        t++;
12
13                    }
14                 
15           }
16           return t; 
17    }
18}