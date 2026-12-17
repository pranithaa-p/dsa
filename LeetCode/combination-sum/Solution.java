1class Solution {
2    public List<List<Integer>> combinationSum(int[] arr, int target) {
3        List<List<Integer>> ans = new ArrayList<>();
4        List<Integer> curr = new ArrayList<>();
5        solve(0, arr, target, curr, ans);
6        return ans;
7    }
8    
9    public void solve(int i, int[] arr, int remtarget, 
10    List<Integer> curr, List<List<Integer>> ans){
11            // base case: reached the end of the array
12            if(remtarget==0){
13                ans.add(new ArrayList<> (curr));
14                return;
15            }
16            if(i==arr.length){
17                return;
18            }
19            
20            //pick the current element
21            if(arr[i] <= remtarget){
22                curr.add(arr[i]);
23                solve(i,arr, remtarget-arr[i], curr, ans);
24                curr.remove(curr.size()-1);
25            }
26            
27            // not pick the current element
28            solve(i+1, arr, remtarget, curr, ans);
29    }
30}
31    
32