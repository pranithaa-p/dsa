1class Solution {
2    public int rob(int[] nums) {
3        int prev2 = 0;
4        int prev1 = 0;
5        for (int n : nums) {
6            int cur = Math.max(prev1, prev2 + n);
7            prev2 = prev1;
8            prev1 = cur;
9        }
10        return prev1;
11    }
12}