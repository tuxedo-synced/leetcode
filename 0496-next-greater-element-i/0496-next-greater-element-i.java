class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> container = new Stack<>();
        Map<Integer,Integer> memory = new HashMap<>();
        for(int i : nums2){
            while(!container.isEmpty() && container.peek() < i){
                int val = container.pop();
                memory.put(val,i);
            }
            container.push(i);
        }
        int n2 = nums2.length ;
        while(!container.isEmpty()){
            int top = container.pop();
            memory.put(top,-1);
        }
        int n1 = nums1.length ;
        int[] ans = new int[n1];
        for(int i = 0 ; i < n1 ; i++){
            ans[i] = memory.get(nums1[i]);
        }
        return ans ;
    }
}