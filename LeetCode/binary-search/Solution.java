1class Solution {
2    public int search(int[] arr, int target) {
3            int low = 0;
4            int high = arr.length-1;
5
6            while(low<=high){
7                int mid = low + (high-low)/2;
8
9                if(arr[mid]==target){
10                    return mid;
11                }else if(target>arr[mid]) low = mid+1;
12                else high = mid - 1;
13            }
14        
15        return -1;
16    }
17}