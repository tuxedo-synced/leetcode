class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        char[] ans = s.toCharArray();
        for(int i = 1 ; i < n ; i+=2){
            ans[i] = (char) (ans[i-1] + (ans[i]-'0'));
        }
        return new String(ans);
    }
}