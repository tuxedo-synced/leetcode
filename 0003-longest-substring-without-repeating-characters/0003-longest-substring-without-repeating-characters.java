class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> memo = new HashSet<>();
        int i = 0 , j = 0 ;
        int n = s.length();
        int maxLength = 0 ;
        while(i < n && j < n){
            while(memo.contains(s.charAt(j))){
                memo.remove(s.charAt(i++));
            }
            memo.add(s.charAt(j));
            maxLength = Math.max(maxLength , j-i+1);
            j++;
        }
        return maxLength;
    }
}