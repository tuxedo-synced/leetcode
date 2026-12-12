class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> memo = new HashMap<>();
        int n = nums.length ;
        for(int i = 0 ; i < n ; i++)
            memo.put(nums[i],memo.getOrDefault(nums[i],0)+1);
        PriorityQueue<Integer> res = new PriorityQueue<>((a,b)->Integer.compare(memo.get(a),memo.get(b)));
        for(int i : memo.keySet()){
            res.offer(i);
            if(res.size() > k){
                res.poll();
            }
        }
        int[] ans = new int[k];
        for(int i = 0 ; i < k ; i++){
            ans[i] = res.poll();
        }
        return ans ;
    }
}