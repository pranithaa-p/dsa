1class Pair{
2    int row;
3    int col;
4    Pair(int row, int col){
5        this.row = row;
6        this.col = col;
7    }
8}
9
10class Solution {
11    public int orangesRotting(int[][] grid) {
12        Queue<Pair> q = new LinkedList<>();
13        int m = grid.length;
14        int n = grid[0].length;
15
16        int[][] vis = new int[m][n];
17        int cnt_fresh = 0;
18
19        for(int i=0;i<m;i++){
20            for(int j=0;j<n;j++){
21                if(grid[i][j]==2){
22                    q.offer(new Pair(i, j));
23                    vis[i][j]=1;
24                }
25                if(grid[i][j]==1) cnt_fresh++;
26            }
27        }
28        
29        if(cnt_fresh==0) return 0;
30
31        //bfs traversal, drow, dcol
32        int[] drow = {-1, 0, 1, 0};
33        int[] dcol = {0, 1, 0, -1};
34        int l = -1;
35
36        while (!q.isEmpty()) {
37            int size = q.size(); 
38
39            for (int i = 0; i < size; i++) { 
40                Pair curr = q.poll();
41                int r = curr.row; 
42                int c = curr.col;
43
44                for (int d = 0; d < 4; d++) {
45                    int nrow = r + drow[d];
46                    int ncol = c + dcol[d];
47                    if (nrow >= 0 && nrow < m && ncol >= 0 && ncol < n 
48                        && grid[nrow][ncol] == 1 && vis[nrow][ncol] == 0) {
49                        q.offer(new Pair(nrow, ncol));
50                        vis[nrow][ncol] = 1;
51                        cnt_fresh--;
52                    }
53                }
54            }
55            l++; // Increment once per level
56        }
57        return cnt_fresh==0 ? l : -1;
58    }
59}