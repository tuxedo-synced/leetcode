class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] ans = new int[2];
        Arrays.fill(ans,-1);
        int n = nums.length ;
        int lb = 0 ;
        int ub = n - 1;
        while(lb < ub){
            int mid = lb + (ub - lb)/2 ;
            if(nums[mid] > target) ub = mid - 1 ;
            else if(nums[mid] < target) lb = mid + 1 ;
            else ub = mid ;
        }
        if(lb < n && nums[lb] == target) ans[0] = lb ; // or ub 
        lb = 0 ;
        ub = n - 1;
        while(lb < ub){
            int mid = lb + (ub - lb + 1)/2 ;
            if(nums[mid] > target) ub = mid - 1 ;
            else if(nums[mid] < target) lb = mid + 1 ;
            else lb = mid ;
        }
        if(lb < n && nums[lb] == target) ans[1] = lb ; // or ub    
        return ans;
    }
}