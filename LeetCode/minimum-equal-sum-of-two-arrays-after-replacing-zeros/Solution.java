1class Solution {
2    public long minSum(int[] nums1, int[] nums2) {
3        long zero1 = 0, zero2 = 0;
4        long sum1 = 0, sum2 = 0;
5
6        for(int x: nums1){
7            if(x==0) zero1++;
8            else sum1+=x;
9        }
10
11        for(int x: nums2){
12            if(x==0) zero2++;
13            else sum2+=x;
14        }
15
16        long min1 = zero1+sum1;
17        long min2 = zero2+sum2;
18
19        if(min1==min2) {
20            return min1;
21        }else if(min1 < min2){
22            if(zero1==0) return -1;
23            else return min2;
24        }else{
25            if(zero2==0) return -1;
26            else return min1;
27        }
28    }
29}