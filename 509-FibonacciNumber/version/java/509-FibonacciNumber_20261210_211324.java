// Last updated: 12/10/2026, 9:13:24 PM
1// class Solution {
2
3//     public int fib(int n) {
4//         int a=0;
5//         int b=1;
6//         int c=0;
7
8        //   if(n==0)
9        //   return 0;
10//         for(int i=2;i<=n;i++){
11//             c=a+b;
12//             a=b;
13//             b=c;
14
15//         }
16//         return b;
17//     }
18
19// }
20class Solution{
21    public int fib(int n){
22        if(n==0)
23        return 0;
24        if(n==1)
25        return 1;
26        return fib(n-1)+fib(n-2);
27    }
28}