1class Solution {
2    int[] parent;
3    int find(int x){
4        if(parent[x]!=x){
5            parent[x]=find(parent[x]);
6        }
7        return parent[x];
8    }
9
10    void union(int a, int b){
11        int pa=find(a);
12        int pb=find(b);
13        if(pa!=pb) parent[pa]=pb;
14    }
15    public int minOperations(int[] nums) {
16        int n = nums.length;
17        HashMap<Integer, Integer> map = new HashMap<>();
18        for(int x:nums){
19            if(!map.containsKey(x)) map.put(x, map.size());
20            
21        }
22        int m=map.size();
23        parent=new int[m];
24
25        for(int i=0;i<m;i++){
26            parent[i]=i;
27        }
28        boolean[] inv=new boolean[m];
29        for(int i=0;i<n/2;i++){
30            int a=map.get(nums[i]);
31            int b=map.get(nums[n-i-1]);
32            if(a!=b){
33                inv[a]=true;
34                inv[b]=true;
35                union(a, b);
36            }
37        }
38        int val=0;
39        int comp=0;
40        for(int i=0;i<m;i++){
41            if(inv[i]) {
42                val++;
43                if(find(i)==i) comp++;
44            }
45        }
46        return val-comp;
47    }
48}