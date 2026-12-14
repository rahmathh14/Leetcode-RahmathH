// Last updated: 12/14/2026, 9:25:00 AM
1class Solution {
2    public boolean canConstruct(String r, String m) {
3        HashMap<Character,Integer> map=new HashMap();
4        for(int i=0;i<m.length();i++){
5            char ch=m.charAt(i);
6        map.put(ch,map.getOrDefault(ch,0)+1);
7        }
8        for(int i=0;i<r.length();i++){
9            char ch=r.charAt(i);
10            if(map.getOrDefault(ch,0)==0)
11            return false;
12
13            map.put(ch,map.get(ch)-1);
14        }
15        return true;
16    }
17}