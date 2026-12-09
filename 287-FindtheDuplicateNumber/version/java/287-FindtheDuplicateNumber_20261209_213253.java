// Last updated: 12/9/2026, 9:32:53 PM
1// class Solution {
2//     public int findDuplicate(int[] nums) {
3
4//         int slow = nums[0];
5//         int fast = nums[0];
6
7//         do {
8//             slow = nums[slow];
9//             fast = nums[nums[fast]];
10//         } while (slow != fast);
11
12//         slow = nums[0];
13
14//         while (slow != fast) {
15//             slow = nums[slow];
16//             fast = nums[fast];
17//         }
18
19//         return slow;
20//     }
21// }
22class Solution {
23    public int findDuplicate(int[] nums) {
24        int a[]=new int[nums.length];
25        int res=0;
26        for(int i=0;i<nums.length;i++){
27            if(a[nums[i]]==1)
28            res=nums[i];
29            a[nums[i]]=1;
30        }
31    
32    return res;
33}
34}