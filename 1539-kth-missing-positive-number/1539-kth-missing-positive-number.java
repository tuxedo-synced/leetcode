class Solution {
    public int findKthPositive(int[] arr, int k) {
        int ans = k ;
        for(int i : arr){
            if(i > ans) break;
            ans++;
        }
        return ans;
    }
}