class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
        Arrays.sort(nums);
        int n = nums.length ;
        int lb = 0 ;
        int ub = n - 1;
        int start = 0 , end = 0 ;
        while(lb < ub){
            int mid = lb + (ub - lb)/2 ;
            if(nums[mid] > target) ub = mid - 1 ;
            else if(nums[mid] < target) lb = mid + 1 ;
            else ub = mid ;
        }
        if(lb < n && nums[lb] == target) start = lb ;
        lb = 0 ;
        ub = n - 1;
        while(lb < ub){
            int mid = lb + (ub - lb + 1)/2 ;
            if(nums[mid] > target) ub = mid - 1 ;
            else if(nums[mid] < target) lb = mid + 1 ;
            else lb = mid ;
        }
        if(lb < n && nums[lb] == target) end = lb ;
        List<Integer> ans = new ArrayList<>();
        if(nums[start] != target) return ans;
        for(int i = start ; i <= end ; i++) ans.add(i);
        return ans;
    }
}