1class Solution {
2    public List<Integer> findMissingElements(int[] nums) {
3        int min = Integer.MAX_VALUE;
4        int max = Integer.MIN_VALUE;
5        Set<Integer> set = new HashSet<>();
6        for (int n : nums) {
7            min = Math.min(min, n);
8            max = Math.max(max, n);
9            set.add(n);
10        }
11
12        List<Integer> ans = new ArrayList<>();
13        for (int i = min; i <= max; i++) {
14            if (!set.contains(i)) {
15                ans.add(i);
16            }
17        }
18        return ans;
19    }
20}