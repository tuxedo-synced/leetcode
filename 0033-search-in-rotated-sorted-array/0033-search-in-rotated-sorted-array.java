class Solution {

    public int getPivot(int[] nums, int lb, int ub) {
        while (lb < ub) {
            int mid = lb + (ub - lb) / 2;
            if (nums[mid] > nums[ub])
                lb = mid + 1;
            else
                ub = mid;
        }
        return ub;
    }

    public int ordinaryBS(int[] nums, int start, int end, int target) {
        int lb = start;
        int ub = end - 1;
        while (lb <= ub) {
            int mid = lb + (ub - lb) / 2;
            if (nums[mid] < target)
                lb = mid + 1;
            else if (nums[mid] > target)
                ub = mid - 1;
            else
                return mid;
        }
        return -1;
    }

    public int search(int[] nums, int target) {
        int n = nums.length;
        int pivot = getPivot(nums, 0, n - 1);
        System.out.println(pivot);
        if (pivot == 0)
            return ordinaryBS(nums, 0, n, target);
        if (target >= nums[pivot] && target <= nums[n - 1])
            return ordinaryBS(nums, pivot, n, target);
        else
            return ordinaryBS(nums, 0, pivot, target);
    }
}