/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int lb = 1 ;
        int ub = n ;
        int minVal = Integer.MAX_VALUE ;
        while(lb <= ub){
            int mid = lb + (ub - lb) / 2 ;
            if(!isBadVersion(mid)){
                lb = mid + 1 ;
            }else if(isBadVersion(mid)){
                minVal = Math.min(minVal,mid);
                ub = mid - 1 ;
            }
        }
        return minVal ;
    }
}