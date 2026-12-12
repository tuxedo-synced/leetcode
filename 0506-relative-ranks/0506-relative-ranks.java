class Solution {
    public String[] findRelativeRanks(int[] score) {
        PriorityQueue<Integer> res = new PriorityQueue<>(
            (a,b) -> Integer.compare(b,a)
        );
        int n = score.length ;
        Map<Integer,Integer> memo = new HashMap<>();

        for(int i = 0 ; i < n ; i++) memo.put(score[i],i);

        for(int i = 0 ; i < n ; i++) res.offer(score[i]);
        String[] ans = new String[n];
        
        int rank = 1 ;

        for(int i = 0 ; i < n ; i++){
            int val = res.poll();
            int idx = memo.get(val);
            if(rank == 1) ans[idx] = "Gold Medal";
            else if(rank == 2) ans[idx] = "Silver Medal";
            else if(rank == 3) ans[idx] = "Bronze Medal";
            else ans[idx] = String.valueOf(rank);
            rank++;
        }
        return ans ;
    }
}