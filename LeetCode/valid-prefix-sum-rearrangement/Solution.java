1class Solution {
2    public int[] rearrangeArray(int[] nums, long k) {
3        Arrays.sort(nums);
4        int left=0;
5        int right=nums.length-1;
6        while(left<right){
7            int temp=nums[left];
8            nums[left]=nums[right];
9            nums[right]=temp;
10
11            left++;
12            right--;
13        }
14        long sum=0;
15        int index=-1;
16        for(int i=0;i<nums.length;i++){
17            sum+=nums[i];
18            if(sum==k){
19                index=i;
20                break;
21            }
22        }
23        if(index==-1)
24        return nums;
25
26        if(index==nums.length-1){
27            return new int[]{};
28            
29        }
30
31        int j=index+1;
32        while(j<nums.length&&nums[j]==nums[0]) j++;
33        if(j==nums.length) return new int[]{};
34        int temp=nums[0];
35        nums[0]=nums[j];
36        nums[j]=temp;
37
38        return nums;
39    }
40}