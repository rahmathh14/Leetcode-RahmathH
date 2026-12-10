// Last updated: 12/10/2026, 10:21:47 AM
1class NumArray {
2    int a[];
3
4    public NumArray(int[] nums) {
5        a=nums;
6    }
7
8    public int sumRange(int l, int r) {
9        int s=0;
10         for(int i=l;i<=r;i++)
11         s+=a[i];
12         return s;
13    }
14}