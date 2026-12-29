1class Solution {
2    public int largestSumAfterKNegations(int[] arr, int k) {
3        //sorting
4        int n = arr.length;
5        for(int i=1;i<n;i++){
6            int key =arr[i];
7            int j = i-1;
8
9            while(j>=0 && arr[j]>key){
10                arr[j+1] = arr[j];
11                j--;
12            }
13            arr[j+1] = key;
14        }
15
16        //flip negative values
17        for(int i = 0;i<n && k>0; i++){
18            if(arr[i]<0){
19                arr[i] = -arr[i];
20                k--;
21            }
22        }
23
24        //finding smallest absolute value
25        int minIndex = 0;
26        for(int i=1;i<n;i++){
27            if(Math.abs(arr[i])<Math.abs(arr[minIndex]))
28                minIndex = i;
29        }
30
31        //if odd k remains flip smallest absolute value
32        if(k%2==1)
33            arr[minIndex] = -arr[minIndex];
34
35        //finding sum
36        int sum = 0;
37        for(int i=0;i<n;i++){
38            sum += arr[i];
39        }
40        return sum;
41    }
42}