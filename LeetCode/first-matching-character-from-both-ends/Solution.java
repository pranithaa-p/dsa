1class Solution {
2    public int firstMatchingIndex(String s) {
3        int n = s.length();
4        for (int i = 0; i < n; i++) {
5            if (s.charAt(i) == s.charAt(n - i - 1)) {
6                return i;
7            }
8        }
9        return -1;
10    }
11}