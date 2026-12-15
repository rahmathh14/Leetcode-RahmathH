// Last updated: 12/15/2026, 9:57:36 AM
1class Solution {
2    public boolean validPalindrome(String s) {
3        int l=0;
4        int r=s.length()-1;
5
6        while(l<r){
7            if(s.charAt(l)!=s.charAt(r))
8                return ispal(s,l+1,r) || ispal(s,l,r-1);
9                l++;
10                r--;
11        
12        }
13        return true;
14    }
15    public boolean ispal(String s,int l, int r){
16        while(l<r){
17            if(s.charAt(l)!=s.charAt(r))
18                return false;
19                l++;
20                r--;
21            
22        }
23        return true;
24    }
25}