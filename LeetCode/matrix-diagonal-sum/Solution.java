1class Solution {
2    public int diagonalSum(int[][] mat) {
3        int sum = 0;
4        
5        for(int i=0,j=0;i<mat.length && j<mat[i].length;i++, j++){
6            sum+=mat[i][j];
7        }
8
9        for(int i=0,j=mat[i].length-1;i<mat.length && j>=0 ;i++, j--){
10            sum+= mat[i][j];
11        }
12        return mat.length%2 != 0 ? sum - mat[mat.length/2][mat[0].length/2] : sum;
13    }
14}