class Solution {

    public boolean check(int[] bloomDay, int n, int mid, int m, int k) {
        int valid = 0;
        int consecutive = 0;
        for (int i : bloomDay) {
            if (i <= mid) {
                consecutive++;
                if (consecutive == k) {
                    valid++;
                    consecutive = 0;
                }
            } else {
                consecutive = 0;
            }
        }
        return valid >= m;
    }

    public int minDays(int[] bloomDay, int m, int k) {
        int n = bloomDay.length;
        int lb = Integer.MAX_VALUE;
        int ub = Integer.MIN_VALUE;
        for (int day : bloomDay) {
            ub = Math.max(ub, day);
            lb = Math.min(lb, day);
        }
        int ans = -1;
        while (lb <= ub) {
            int mid = lb + (ub - lb) / 2;
            if (check(bloomDay, n, mid, m, k)) {
                ans = mid;
                ub = mid - 1;
            } else {
                lb = mid + 1;
            }
        }
        return ans;
    }
}