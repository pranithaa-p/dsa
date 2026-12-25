1class Solution {
2    public int maxArea(int[] height) {
3        int l = 0;
4        int r = height.length - 1;
5        int max = 0;
6
7        while (l < r) {
8            int h = height[l] < height[r] ? height[l] : height[r];
9            int w = r - l;
10            int area = h * w;
11            if (area > max) {
12                max = area;
13            }
14
15            if (height[l] < height[r]) {
16                l++;
17            } else {
18                r--;
19            }
20        }
21
22        return max;
23    }
24}