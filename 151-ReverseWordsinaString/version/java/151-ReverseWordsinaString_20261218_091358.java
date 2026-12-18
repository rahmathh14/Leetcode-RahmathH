// Last updated: 12/18/2026, 9:13:58 AM
1class Solution {
2    public String reverseWords(String s) {
3
4       String words[]=s.trim().split("\\s+");
5       StringBuilder ss=new StringBuilder();
6       for(int i=words.length-1;i>=0;i--){
7        ss.append(words[i]);
8        if(i!=0)
9        ss.append(" ");
10       }
11      
12       return ss.toString();
13
14    }
15}