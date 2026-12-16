1class Solution {
2    public int search(int[] nums, int target) {
3        int n = nums.length;
4        int low = 0;
5        int high = n-1;
6
7        while(low <= high){
8            int mid = (low+high)/2;
9
10            if(nums[mid] == target) return mid;
11            else if(nums[mid] > target) high = mid - 1;
12            else low = mid + 1;
13        }
14        return -1;
15    }
16}