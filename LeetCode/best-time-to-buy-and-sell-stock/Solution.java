1class Solution {
2    public int maxProfit(int[] prices) {
3        int min = prices[0];
4        int ans = 0;
5
6        for(int i=1;i<prices.length;i++){
7            int p = prices[i] - min;
8            if(p > ans) ans = p;
9            if(prices[i]<min) min = prices[i];
10        }
11        return ans;
12    }
13    
14}