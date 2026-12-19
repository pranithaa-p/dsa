1class Solution {
2    public long maxScore(int[][] events, int[][] transitionCost, int[] decay) {
3        int n = events.length;
4        long[][] prefix = new long[3][n+1];
5
6        for(int i=0;i<3;i++){
7            for(int j=0;j<n;j++){
8                prefix[i][j+1]=prefix[i][j]+events[j][i];
9            }
10        }
11        long[][] dp = new long[n][3];
12
13        for(int i=0;i<n;i++){
14            for(int j=0;j<3;j++){
15                dp[i][j]=Long.MIN_VALUE;
16                for(int k=0;k<=i;k++){
17                    int len = i-k+1;
18
19                    long points = prefix[j][i+1]-prefix[j][k];
20                    long penal = (long)decay[j]*len*(len-1)/2;
21                    long prev = 0;
22                    if(k>0){
23                        prev=Long.MIN_VALUE;
24
25                        for(int p = 0;p<3;p++){
26                            if(p!=j){
27                                prev = Math.max(prev, dp[k-1][p]-transitionCost[p][j]);
28                            }
29                        }
30                    }
31                    long curr = prev+points-penal;
32                    dp[i][j] = Math.max(dp[i][j], curr);
33                }
34            }
35        }
36        return Math.max(dp[n-1][0], Math.max(dp[n-1][1], dp[n-1][2]));
37    }
38}