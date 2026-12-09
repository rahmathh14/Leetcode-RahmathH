// Last updated: 12/9/2026, 12:22:15 PM
1class Solution {
2    public int findKthLargest(int[] nums, int k) {
3           PriorityQueue<Integer> pq=new PriorityQueue<>();
4        for(int ele:nums){
5            if(pq.size()<k){
6            pq.add(ele);
7        }else if(ele >pq.peek()){
8            pq.poll();
9            pq.add(ele);
10        }
11    }return pq.peek();
12
13        
14    }
15}