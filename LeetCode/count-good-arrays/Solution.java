1class Solution {
2    public int countGoodArrays(int[] nums) {
3        int MOD = (int) 1e9 + 7;
4
5        int max = 0;
6        for(int x:nums){
7            max = Math.max(max, x);
8        }
9
10        long[] dp = new long[max+2];
11
12        for(int v = 1;v<=nums[0];v++){
13            dp[v]=1;
14        }
15
16        for(int i=1;i< nums.length;i++){
17            long[] next = new long[max+2];
18
19            for(int j=1;j<=nums[i];j++){
20                next[j] = (dp[j-1]+dp[j]+dp[j+1])%MOD;
21            }
22            dp = next;
23        }
24        long ans  = 0;
25        for(int i = 1;i<=nums[nums.length-1];i++){
26            ans = (ans+dp[i])%MOD;
27        }
28
29        return (int)ans;
30    }
31}