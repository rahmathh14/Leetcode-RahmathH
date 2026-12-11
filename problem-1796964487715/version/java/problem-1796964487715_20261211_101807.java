// Last updated: 12/11/2026, 10:18:07 AM
1class Solution {
2    public double myPow(double x, int n) {
3        long p=n;
4        if(p<0){
5           
6            p=-p;
7        }
8        double a=1.0;
9        while(p>0){
10                if(p%2==1)
11                a=a*x;
12                x*=x;
13                p/=2;
14        }
15        if(n<0)
16        return 1.0/a;
17        return a;
18    }
19}