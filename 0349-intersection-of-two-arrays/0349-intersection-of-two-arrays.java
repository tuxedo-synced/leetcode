class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashMap<Integer,Integer> hm = new HashMap<>();
        int[] ans = (nums1.length > nums2.length)? new int[nums2.length] : new int[nums1.length] ;
        for(int i : nums1){
            if(!hm.containsKey(i)){
                hm.put(i,1);
            }
        }
        int ansIdx = 0;
        for(int i : nums2){
            if(hm.containsKey(i)){
                ans[ansIdx] = i ;
                ansIdx++;
                hm.remove(i);
            }
        }
        return Arrays.copyOf(ans,ansIdx);
    }
}