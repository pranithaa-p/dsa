1class Solution {
2    public int minDistance(String word1, String word2) {
3        int m = word1.length();
4        int n = word2.length();
5        int[][] dp = new int[m + 1][n + 1];
6
7        for (int i = 0; i <= m; i++) {
8            dp[i][0] = i;
9        }
10        for (int j = 0; j <= n; j++) {
11            dp[0][j] = j;
12        }
13
14        for (int i = 1; i <= m; i++) {
15            for (int j = 1; j <= n; j++) {
16                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
17                    dp[i][j] = dp[i - 1][j - 1];
18                } else {
19                    int rep = dp[i - 1][j - 1];
20                    int del = dp[i - 1][j];
21                    int ins = dp[i][j - 1];
22                    int best = rep < del ? rep : del;
23                    if (ins < best) {
24                        best = ins;
25                    }
26                    dp[i][j] = 1 + best;
27                }
28            }
29        }
30
31        return dp[m][n];
32    }
33}