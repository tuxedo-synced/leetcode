class Solution {

    public int hd(int a , int b){
        int res = a ^ b ;
        return Integer.bitCount(res);
    }

    public int totalHammingDistance(int[] nums) {
        int n = nums.length ;
        int sum = 0 ;
        for(int i = 0 ; i < n-1 ; i++){
            for(int j = i+1 ; j < n ; j++){
                sum+=hd(nums[i],nums[j]);
            }
        }
        return sum ;
    }
}