1class Solution {
2    public int maxLevel(int x, int fastRate, int slowRate, int t) {
3        while(x<100){
4            int time;
5
6            if(x<70) time = fastRate;
7            else time = slowRate;
8
9            if(t<time) break;
10            t-=time;
11            x++;
12        }
13        return x;
14    }
15}