class Solution {
    boolean pT(int n){
        if(n == 1) return true ;
        if(n == 0) return false ;
        if(n % 3 != 0) return false ;
        return pT(n/3);
    }
    public boolean isPowerOfThree(int n) {
        return pT(n);
    }
}