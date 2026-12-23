class Solution {

    public int getPivot(int[] nums , int lb , int ub){
        while(lb < ub){
            int mid = lb + (ub-lb)/2 ;
            if(nums[mid] > nums[ub]) lb = mid + 1;
            else ub = mid ;
        }
        return lb ;
    }

    public int getIdx(int[] nums , int lb , int ub, int target){
        while(lb <= ub){
            int mid = lb + (ub - lb)/2 ;
            if(nums[mid] > target) ub = mid - 1 ;
            else if(nums[mid] < target) lb = mid + 1 ;
            else return mid;
        }
        return -1;
    }

    public int search(int[] nums, int target) {
        int n = nums.length ;
        int pivot = getPivot(nums,0,n-1);
        System.out.print(pivot);
        if(pivot == 0) return getIdx(nums,0,n-1,target);
        if(nums[n-1] < target) return getIdx(nums,0,pivot-1,target); 
        else return getIdx(nums,pivot,n-1,target); 
    }
}