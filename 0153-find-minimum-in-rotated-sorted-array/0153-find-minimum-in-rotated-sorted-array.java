class Solution {
    public int findMin(int[] nums) {
        int n = nums.length ;
        int lb = 0 ;
        int ub = n - 1;
        int ans = 5000 ;
        while(lb <= ub){
            int mid = lb + (ub - lb)/2 ;
            if(nums[mid] >= nums[lb]){
                ans = Math.min(ans,nums[lb]);
                lb = mid + 1 ;
            }else{
                ans = Math.min(ans,nums[mid]);
                ub = mid - 1 ;
            }
        }
        return ans;
    }
}