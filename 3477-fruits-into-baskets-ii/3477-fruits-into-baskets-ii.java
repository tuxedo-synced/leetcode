class Solution {
    public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
        int n = fruits.length;
        int ans = 0;
        int[] used = new int[n];
        for (int fruit : fruits) {
            boolean placed = false;

            for (int i = 0; i < n; i++) {
                if (used[i] == 0 && baskets[i] >= fruit) {
                    used[i] = 1;
                    placed = true;
                    break;
                }
            }

            if (!placed)
                ans++;
        }
        return ans;
    }
}