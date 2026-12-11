class Solution {

    public int comf(Map<Character,Integer> memo){
        return memo.values().stream().max(Integer::compareTo).orElse(0);
    }

    public int characterReplacement(String s, int k) {
        int n = s.length();
        Map<Character,Integer> memo = new HashMap<>();
        int maxCount = 0 ;
        int i = 0 , j = 0 ;
        while(i < n && j < n){      // o(n)
            memo.put(s.charAt(j),memo.getOrDefault(s.charAt(j),0)+1);
            int countOfMostFrequent = comf(memo);   // o(26)
            int windowSize = j - i + 1 ;
            if(windowSize - countOfMostFrequent <= k) maxCount = Math.max(maxCount,windowSize);
            else{
                memo.put(s.charAt(i),memo.get(s.charAt(i))-1);
                i++;
            }
            j++;
        }
        return maxCount ;
    }
}