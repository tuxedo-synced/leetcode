/** 
 * Forward declaration of guess API.
 * @param  num   your guess
 * @return 	     -1 if num is higher than the picked number
 *			      1 if num is lower than the picked number
 *               otherwise return 0
 * int guess(int num);
 */

public class Solution extends GuessGame {
    public int guessNumber(int n) {
        int lb = 1 ;
        int ub = n ;
        while(lb < ub){
            int mid = lb + ((ub - lb) / 2);
            if(guess(mid) == -1) ub = mid - 1 ;
            else if(guess(mid) == 1) lb = mid + 1 ;
            else return mid ;
        }
        return lb ;
    }
}