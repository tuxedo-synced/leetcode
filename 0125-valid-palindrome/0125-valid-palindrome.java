class Solution {

    public boolean iP(String s , int i , int j){
        if(i >= j) return true ;
        if(!Character.isAlphabetic(s.charAt(i)) && !Character.isDigit(s.charAt(i))){
            return iP(s,i+1,j);
        }
        if(!Character.isAlphabetic(s.charAt(j)) && !Character.isDigit(s.charAt(j))){
            return iP(s,i,j-1);
        }
        if(s.charAt(i) != s.charAt(j)) return false;
        return iP(s,i+1,j-1);
    }

    public boolean isPalindrome(String s) {
        return iP(s.toLowerCase(),0,s.length()-1);
    }
}