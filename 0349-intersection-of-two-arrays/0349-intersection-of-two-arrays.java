class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> ans = new HashSet<>();
        for(int i : nums1) ans.add(i);
        int[] res = new int[Math.min(nums1.length,nums2.length)];
        int k = 0 ;
        for(int i : nums2){
            if(ans.remove(i)) res[k++] = i ;
        }
        return Arrays.copyOf(res,k);
    }
}