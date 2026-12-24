// Last updated: 12/24/2026, 9:15:13 AM
1class Solution {
2    public int findKthLargest(int[] nums, int k) {
3        int n=nums.length;
4        Arrays.sort(nums);
5        return nums[n-k];
6    //        PriorityQueue<Integer> pq=new PriorityQueue<>();
7    //     for(int ele:nums){
8    //         if(pq.size()<k){
9    //         pq.add(ele);
10    //     }else if(ele >pq.peek()){
11    //         pq.poll();
12    //         pq.add(ele);
13    //     }
14    // }return pq.peek();
15    }
16}