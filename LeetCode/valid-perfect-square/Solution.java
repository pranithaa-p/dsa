1class Solution {
2    public boolean isPerfectSquare(int num) {
3         for(long i=1;i*i<=num;i++){
4                if(i*i==num) return true;
5         }
6         return false;
7    }
8}