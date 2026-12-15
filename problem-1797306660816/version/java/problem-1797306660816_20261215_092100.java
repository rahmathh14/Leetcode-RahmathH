// Last updated: 12/15/2026, 9:21:00 AM
1class Solution {
2    public int longestPalindrome(String s) {
3        int c=0;
4        int arr[]=new int[128];
5        boolean o=false;
6        for(int i=0;i<s.length();i++){
7            arr[s.charAt(i)]++;
8        }
9        for(int i=0;i<128;i++){
10            if(arr[i]%2==0)
11            c+=arr[i];
12            else{
13                c+=arr[i]-1;
14                o=true;
15            }
16        }
17        if(o)
18        c++;
19        return c;
20    }
21}