// Last updated: 12/15/2026, 9:02:26 AM
1class Solution {
2    public int romanToInt(String s) {
3       int sum=0;
4       for(int i=0;i<s.length();i++){
5        int c=0;
6        int n=0;
7
8        switch(s.charAt(i)){
9            case 'I':c=1;break;
10            case 'V':c=5;break;
11            case 'X':c=10;break;
12            case 'L':c=50;break;
13            case 'C':c=100;break;
14            case 'D':c=500;break;
15            case 'M':c=1000;break;
16        }
17        if(i+1<s.length()){
18        switch(s.charAt(i+1)){
19            case 'I':n=1;break;
20            case 'V':n=5;break;
21            case 'X':n=10;break;
22            case 'L':n=50;break;
23            case 'C':n=100;break;
24            case 'D':n=500;break;
25            case 'M':n=1000;break;
26        }
27        }
28        if(c<n){
29            sum-=c;}
30        else
31              sum+=c;       
32       }
33      return sum;
34    }
35}