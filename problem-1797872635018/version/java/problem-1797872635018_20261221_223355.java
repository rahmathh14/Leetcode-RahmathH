// Last updated: 12/21/2026, 10:33:55 PM
1class Solution {
2    public List<List<Integer>> subsets(int[] nums) {
3        List<List<Integer>>ans=new ArrayList<>();
4        ans.add(new ArrayList<>());
5        for(int n:nums){
6            int s=ans.size();
7            for(int i=0;i<s;i++){
8            List<Integer>t=new ArrayList<>(ans.get(i));
9            t.add(n);
10            ans.add(t);
11            }
12        }
13        return ans;
14    }
15}