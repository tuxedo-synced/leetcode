class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Stack<Integer> container = new Stack<>();
        int n = nums.length ;
        int[] ans = new int[n];
        Arrays.fill(ans,-1);
        for(int i = 0 ; i < 2*n ; i++){
            int idx = i % n ;
            while(!container.isEmpty() && nums[container.peek()] < nums[idx]){
                int id = container.pop();
                ans[id] = nums[idx] ;
            }
            container.push(idx);
        }
        return ans ;
    }
}

/*



*/