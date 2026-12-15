// Last updated: 12/15/2026, 9:14:39 AM
1class Solution {
2    public String longestCommonPrefix(String[] strs) {
3        String s=strs[0];
4        for(int i=1;i<strs.length;i++){
5            while(!strs[i].startsWith(s)){
6                s=s.substring(0,s.length()-1);
7                if(s.length()==0)
8                return "";
9            }
10        }
11        return s;
12    }
13}