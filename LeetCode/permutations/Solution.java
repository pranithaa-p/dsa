1class Solution {
2
3    public void f(int l, List<Integer> temp, int[] vis, List<List<Integer>> ans, int[] arr){
4        if(l==arr.length){
5            ans.add(new ArrayList<>(temp));
6            return;
7        }
8
9        for(int i=0;i<arr.length;i++){
10            if(vis[i]==1) continue;
11
12            vis[i]=1;
13            temp.add(arr[i]);
14            f(l+1, temp, vis, ans, arr);
15            temp.remove(temp.size()-1);
16            vis[i]=0;
17        }
18    }
19    public List<List<Integer>> permute(int[] nums) {
20        List<List<Integer>> ans = new ArrayList<>();
21        List<Integer> temp = new ArrayList<>();
22        int[] visited = new int[nums.length];
23        f(0, temp, visited, ans, nums);
24        return ans;
25    }
26}