1class Solution {
2    public int findCenter(int[][] edges) {
3        int u0 = edges[0][0];
4        int v0 = edges[0][1];
5        int u1 = edges[1][0];
6        int v1 = edges[1][1];
7
8        if (u0 == u1 || u0 == v1) {
9            return u0;
10        }
11        return v0;
12    }
13}