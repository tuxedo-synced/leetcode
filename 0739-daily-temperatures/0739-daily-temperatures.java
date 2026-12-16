class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length ;
        int[] ans = new int[n];
        Stack<Integer> idxs = new Stack<>();
        for(int i = 0 ; i < n ; i++){
            while(!idxs.isEmpty() && temperatures[i] > temperatures[idxs.peek()]){
                int id = idxs.pop();
                ans[id] = i - id ;
            }
            idxs.push(i);
        }
        return ans ;
    }
}