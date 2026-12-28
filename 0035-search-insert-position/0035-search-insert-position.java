class Solution {
    public int searchInsert(int[] nums, int target) {
        int n = nums.length ;
        int lb = 0 ;
        int ub = n - 1 ;
        while(lb <= ub){
            int mid = lb + (ub - lb)/2 ;
            if(nums[mid] > target) ub = mid - 1 ;
            else if(nums[mid] < target) lb = mid + 1 ;
            else return mid ;
        }
        return lb;
    }
}