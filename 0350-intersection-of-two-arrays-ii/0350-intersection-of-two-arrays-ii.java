class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        HashMap<Integer,Integer> hm = new HashMap<>();
        int[] ans = (nums1.length > nums2.length)? new int[nums2.length] : new int[nums1.length] ;
        for(int i : nums1){
            if(!hm.containsKey(i)){
                hm.put(i,1);
            }else{
                int val = hm.get(i);
                hm.replace(i,val+1);
            }
        }
        int ansIdx = 0;
        for(int i : nums2){
            if(hm.containsKey(i)){
                if(hm.get(i) == 0){
                    hm.remove(i);
                    continue;
                }
                hm.replace(i,hm.get(i)-1);
                ans[ansIdx] = i ;
                ansIdx++;
            }
        }
        return Arrays.copyOf(ans,ansIdx); 
    }
}