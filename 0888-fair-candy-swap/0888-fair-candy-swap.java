class Solution {
    public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
        int[] ans = new int[2];
        int sumA = Arrays.stream(aliceSizes).sum();
        int sumB = Arrays.stream(bobSizes).sum();
        Arrays.sort(aliceSizes);
        Arrays.sort(bobSizes);
        for(int val : bobSizes){
            int t = ((sumA - sumB)/2) + val ;
            if(Arrays.binarySearch(aliceSizes , t) >= 0){
                ans[0] = t ;
                ans[1] = val ;
                return ans;
            }
        }
        return ans;
    }
}