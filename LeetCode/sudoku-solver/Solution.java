1class Solution {
2    private final boolean[][] rows = new boolean[9][9];
3    private final boolean[][] cols = new boolean[9][9];
4    private final boolean[][] boxes = new boolean[9][9];
5
6    public void solveSudoku(char[][] board) {
7        for (int r = 0; r < 9; r++) {
8            for (int c = 0; c < 9; c++) {
9                char ch = board[r][c];
10                if (ch != '.') {
11                    int d = ch - '1';
12                    int b = (r / 3) * 3 + (c / 3);
13                    rows[r][d] = cols[c][d] = boxes[b][d] = true;
14                }
15            }
16        }
17        backtrack(board, 0, 0);
18    }
19
20    private boolean backtrack(char[][] board, int r, int c) {
21        if (r == 9) {
22            return true;
23        }
24        if (c == 9) {
25            return backtrack(board, r + 1, 0);
26        }
27        if (board[r][c] != '.') {
28            return backtrack(board, r, c + 1);
29        }
30
31        int b = (r / 3) * 3 + (c / 3);
32        for (int d = 0; d < 9; d++) {
33            if (!rows[r][d] && !cols[c][d] && !boxes[b][d]) {
34                board[r][c] = (char) ('1' + d);
35                rows[r][d] = cols[c][d] = boxes[b][d] = true;
36
37                if (backtrack(board, r, c + 1)) {
38                    return true;
39                }
40
41                board[r][c] = '.';
42                rows[r][d] = cols[c][d] = boxes[b][d] = false;
43            }
44        }
45        return false;
46    }
47}