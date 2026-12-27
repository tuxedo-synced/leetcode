class Solution {
    public int searchInsert(int[] nums, int target) {
        int n = nums.length;
        int lb = 0;
        int ub = n - 1;
        int t = 0;
        while (lb < ub) {
            int mid = lb + (ub - lb) / 2;
            if (nums[mid] > target) {
                ub = mid - 1;
            } else if (nums[mid] < target) {
                lb = mid + 1;
            } else
                return mid;
        }
        if (nums[lb] < target)
            return lb + 1;
        return lb;
    }
}