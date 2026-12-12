// Last updated: 12/12/2026, 10:31:47 AM
1class Solution {
2    public boolean uniqueOccurrences(int[] arr) {
3      HashMap<Integer,Integer>m=new HashMap<>();
4      HashSet<Integer>s=new HashSet<>();
5      for(int i=0;i<arr.length;i++){
6        m.put(arr[i],m.getOrDefault(arr[i],0)+1);
7        
8      } 
9     for(int n: m.values()){
10        if(s.contains(n))
11        return false;
12        else
13        s.add(n);
14     }
15     return true;
16    }
17}