1class Solution {
2    public int diagonalSum(int[][] mat) {
3        int lsum=0, rsum=0;
4        int num=0;
5
6        for(int i=0;i<mat.length;i++){
7            for(int j=0;j<mat[0].length;j++){
8                if(mat.length%2!=0) num = mat[i/2][j/2];
9                if(i==j) lsum+=mat[i][j];
10                if(i== mat.length-j-1) rsum+=mat[i][j];
11            }
12        }
13        if(mat.length%2==0) return lsum+rsum;
14        else return lsum+rsum-num;
15    }
16}