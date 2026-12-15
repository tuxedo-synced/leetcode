class Solution {
    
    public void add(int[] nums, int n ,int val, List<List<Integer>> ans){
        if(val >= (1 << n)) return ;
        String bval = Integer.toBinaryString(val);
        System.out.println(bval);
        int len = bval.length();
        List<Integer> subset = new ArrayList<>();
        for(int i = len - 1 ; i >= 0 ; i--){
            if(bval.charAt(i) == '1'){
              subset.add(nums[len-i-1]);
            }
        }
        ans.add(subset);
        add(nums,n,val+1,ans);
        return;
    }
    
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        add(nums,nums.length,0,ans);
        return ans;
    }
}