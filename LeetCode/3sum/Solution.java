1import java.util.*;
2
3class Solution {
4    public List<List<Integer>> threeSum(int[] nums) {
5        List<List<Integer>> res = new ArrayList<>();
6        Arrays.sort(nums);
7
8        for (int i = 0; i < nums.length - 2; i++) {
9            if (nums[i] > 0) break;
10            if (i > 0 && nums[i] == nums[i - 1]) continue;
11
12            int left = i + 1;
13            int right = nums.length - 1;
14
15            while (left < right) {
16                int sum = nums[i] + nums[left] + nums[right];
17
18                if (sum == 0) {
19                    res.add(Arrays.asList(nums[i], nums[left], nums[right]));
20                    left++;
21                    right--;
22
23                    while (left < right && nums[left] == nums[left - 1]) left++;
24                    while (left < right && nums[right] == nums[right + 1]) right--;
25                } else if (sum < 0) {
26                    left++;
27                } else {
28                    right--;
29                }
30            }
31        }
32
33        return res;
34    }
35}