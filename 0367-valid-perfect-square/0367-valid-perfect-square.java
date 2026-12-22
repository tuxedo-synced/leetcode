class Solution {
    public boolean isPerfectSquare(int num) {
        long lb = 1 ;
        long ub = num ;
        while(lb < ub){
            long mid = lb + ((ub - lb) / 2) ;
            if(mid*mid > num) ub = mid - 1 ;
            else if(mid*mid < num) lb = mid + 1 ;
            else return true;
        }
        return ub*ub == num ;
    }
}