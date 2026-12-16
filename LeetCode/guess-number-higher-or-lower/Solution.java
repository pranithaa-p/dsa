1/** 
2 * Forward declaration of guess API.
3 * @param  num   your guess
4 * @return 	     -1 if num is higher than the picked number
5 *			      1 if num is lower than the picked number
6 *               otherwise return 0
7 * int guess(int num);
8 */
9
10public class Solution extends GuessGame {
11    public int guessNumber(int n) {
12        int low = 0;
13        int high = n;
14
15        while(low<=high){
16            int mid = low + (high-low)/2;
17            int res = guess(mid);
18
19            if(res == 0) return mid;
20            else if(res == 1) low = mid+1;
21            else high = mid-1;
22        }
23        return -1;
24    }
25}