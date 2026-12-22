class Solution {
    public int minDeletion(String s, int k) {
        Map<Character,Integer> hm = new HashMap<>();
        for(int i = 0 ; i < s.length() ; i++) hm.put(s.charAt(i),hm.getOrDefault(s.charAt(i),0)+1);
        List<Integer> counts = new ArrayList<>();
        for(int val : hm.values()) counts.add(val);
        Collections.sort(counts);
        int ans = 0 ;
        int numOfDistinct = hm.size();
        for(int i = 0 ; i < counts.size() ; i++){
            if(numOfDistinct <= k) return ans ;
            ans+=counts.get(i);
            numOfDistinct-=1;
        }
        return ans;
    }
}