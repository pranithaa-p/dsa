1class Solution {
2
3    public void union(int u, int v, int[] rank, int[] parent){
4        int pu = findParent(u, parent);
5        int pv = findParent(v, parent);
6    
7        if(pu==pv) return;
8        if(rank[pu]<rank[pv]) parent[pu] = pv;
9        else if(rank[pu]>rank[pv]) parent[pv] = pu;
10        else {
11            parent[pu] = pv;
12            rank[pv]++;
13        }
14    }
15    
16    public int findParent(int node, int[] parent){
17        if(parent[node]==node) return node;
18        return parent[node]=findParent(parent[node], parent);
19    }
20
21    public int makeConnected(int n, int[][] edges) {
22        int[] parent = new int[n];
23        int[] rank = new int[n];
24        int extra = 0;
25
26        for(int i=0;i<n;i++){
27            parent[i] = i;
28        }
29
30        for(int[] edge: edges){
31            int pu = findParent(edge[0], parent);
32            int pv = findParent(edge[1], parent);
33
34            if(pu==pv) extra++;
35            else union(pu, pv, rank, parent);
36        }
37
38        int comp = 0;
39        for(int i=0;i<n;i++){
40        if(parent[i]==i) comp++;
41        }
42
43        if(extra>= comp-1) return comp-1;
44        else return -1;
45    }
46}