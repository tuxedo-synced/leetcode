class Solution {
    public int arrangeCoins(int n) {
        long lb = 1 ;
        long ub = n ;
        while(lb <= ub){
            long mid = lb + ((ub-lb)/2);
            long t = mid*(mid+1)/2 ;
            if(t > n) ub = mid - 1 ;
            else lb = mid + 1 ;
        }
        return (int) ub;
    }
}