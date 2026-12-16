1class Solution {
2    public int searchInsert(int[] nums, int target) {
3        int low = 0;
4        int high = nums.length-1;
5
6        while(low<=high){
7            int mid = low+(high-low)/2;
8
9            if(nums[mid]==target) return mid;
10            else if(nums[mid]<target) low = mid+1;
11            else high = mid-1;
12        }
13        return low;
14    }
15}