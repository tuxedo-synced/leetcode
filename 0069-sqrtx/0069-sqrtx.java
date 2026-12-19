class Solution {
    public int mySqrt(int x) {
        int lb = 0 ;
        int hb = x ; 
        while(lb <= hb){
            int mid = lb + (hb-lb)/2 ;
            if((long) mid*mid > x) hb = mid - 1 ;
            else if((long) mid*mid < x) lb = mid + 1 ;
            else return mid ;
        }
        return hb ;
    }
}