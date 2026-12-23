class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length ;
        int cols = matrix[0].length ;
        int lb = 0 ;
        int ub = rows*cols-1;
        while(lb <= ub){
            int mid = lb + (ub-lb)/2 ;
            int val ;
            if(mid < cols) val = matrix[0][mid];
            else val = matrix[mid/cols][mid%cols];
            if(val > target) ub = mid-1 ;
            else if(val < target) lb = mid + 1 ;
            else return true;
        }
        return false;
    }
}