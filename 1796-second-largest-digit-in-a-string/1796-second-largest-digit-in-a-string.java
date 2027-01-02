class Solution {
    public int secondHighest(String s) {
        String result = String.join("", s.split("[a-z]+"));
        int maxVal = -1 ;
        int maxVal2 = -1 ;
        for(int i = 0 ; i < result.length() ; i++){
            int digit = result.charAt(i) - '0';
            if(digit > maxVal){
                maxVal2 = maxVal;
                maxVal = result.charAt(i)-'0';
            }
            else if(digit > maxVal2 && digit < maxVal){
                maxVal2 = digit;
            }
        }
        return maxVal2;
    }
}