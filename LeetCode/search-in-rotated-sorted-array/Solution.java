1class Solution {
2    public int search(int[] arr, int target) {
3        int low = 0;
4        int high = arr.length - 1;
5        int num = -1;
6
7        while(low<=high){
8            int mid = low + (high-low)/2;
9
10            if(arr[mid]==target){
11                return mid;
12            }else if (arr[low]<=arr[mid]){
13                if(arr[low] <= target && target < arr[mid]) high = mid - 1;
14                else low = mid + 1;
15            }else{
16                if(arr[mid]<target && target <= arr[high]) low = mid+1;
17                else high = mid - 1;
18            }
19        }
20        return num;
21    }
22}