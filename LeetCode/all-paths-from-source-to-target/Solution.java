1class Solution {
2    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
3        List<List<Integer>> ans = new ArrayList<>();
4        List<Integer> path = new ArrayList<>();
5        path.add(0);
6        dfs(0, graph, path, ans);
7        return ans;
8    }
9
10    private void dfs(int node, int[][] graph, List<Integer> path, List<List<Integer>> ans) {
11        if (node == graph.length - 1) {
12            ans.add(new ArrayList<>(path));
13            return;
14        }
15        for (int next : graph[node]) {
16            path.add(next);
17            dfs(next, graph, path, ans);
18            path.remove(path.size() - 1);
19        }
20    }
21}