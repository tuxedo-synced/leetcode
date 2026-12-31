class Solution {
    public int findKthPositive(int[] arr, int k) {
        int n = arr.length ;
        int lb = 0 ;
        int ub = n - 1 ;
        while(lb <= ub){
            int mid = lb + (ub - lb)/2 ;
            int t = arr[mid]-(mid+1) ;
            if(t >= k) ub = mid-1 ;
            else lb = mid+1 ;
        }
        // arr[ub]+(k-(arr[ub]-(ub+1)))
        return k+ub+1;
        // return lb+k;
    }
}