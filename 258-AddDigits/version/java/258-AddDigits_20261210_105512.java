// Last updated: 12/10/2026, 10:55:12 AM
1class Solution {
2    public int addDigits(int num) {
3        while(num>=10){
4            int sum=0;
5            while(num>0){
6                int t=num%10;
7                sum+=t;
8                num/=10;
9            }
10            num=sum;
11        }
12        return num;
13    }
14}