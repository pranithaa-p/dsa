1class Solution {
2    public char[][] rotateTheBox(char[][] box) {
3
4        int m = box.length;
5        int n = box[0].length;
6
7        for (int i = 0; i < m; i++) {
8
9            int pos = n - 1;
10            for (int j = n - 1; j >= 0; j--) {
11                if (box[i][j] == '*') {
12                    pos = j - 1;
13                }
14
15                else if (box[i][j] == '#') {
16                    box[i][j] = '.';
17                    box[i][pos] = '#';
18                    pos--;
19                }
20            }
21        }
22
23        char[][] ans = new char[n][m];
24        for (int i = 0; i < m; i++) {
25            for (int j = 0; j < n; j++) {
26                ans[j][m - 1 - i] = box[i][j];
27            }
28        }
29
30        return ans;
31    }
32}