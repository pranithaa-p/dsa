1class Solution {
2    public int largestSumAfterKNegations(int[] nums, int k) {
3        int sum=0;
4        for(int i=0;i<k;i++){
5            Arrays.sort(nums);
6            nums[0] = -nums[0];
7        }
8
9        for(int i=0;i<nums.length;i++){
10            sum+=nums[i];
11        }
12        return sum;
13    }
14}