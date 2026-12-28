1import java.util.*;
2
3class Solution {
4    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
5        Map<Integer, Integer> nextGreater = new HashMap<>();
6        Deque<Integer> stack = new ArrayDeque<>();
7
8        for (int num : nums2) {
9            while (!stack.isEmpty() && num > stack.peek()) {
10                nextGreater.put(stack.pop(), num);
11            }
12            stack.push(num);
13        }
14
15        int[] ans = new int[nums1.length];
16        for (int i = 0; i < nums1.length; i++) {
17            ans[i] = nextGreater.getOrDefault(nums1[i], -1);
18        }
19
20        return ans;
21    }
22}