class Solution {
    public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
        int[] ans = new int[2];
        int sumA = Arrays.stream(aliceSizes).sum();
        int sumB = Arrays.stream(bobSizes).sum();
        Set<Integer> alice = new HashSet<>();
        int diff = (sumA - sumB)/2 ;
        for(int val : aliceSizes) alice.add(val);
        for(int val : bobSizes){
            int t = diff + val ;
            if(alice.contains(t)){
                return new int[]{t,val};
            }
        }
        return new int[]{};
    }
}