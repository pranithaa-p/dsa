1class Solution {
2    private final Map<Integer, List<Integer>> indexMap = new HashMap<>();
3    private final Random random = new Random();
4
5    public Solution(int[] nums) {
6        for (int i = 0; i < nums.length; i++) {
7            indexMap.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
8        }
9    }
10    
11    public int pick(int target) {
12        List<Integer> indices = indexMap.get(target);
13        int randomIdx = random.nextInt(indices.size());
14        return indices.get(randomIdx);
15    }
16}
17
18/**
19 * Your Solution object will be instantiated and called as such:
20 * Solution obj = new Solution(nums);
21 * int param_1 = obj.pick(target);
22 */