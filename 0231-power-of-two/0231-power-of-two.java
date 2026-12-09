class Solution {

    boolean pTwo(int n){
        if(n == 1) return true ;
        if(n % 2 != 0 || n == 0) return false;
        return pTwo(n/2);
    }

    public boolean isPowerOfTwo(int n) {
        return pTwo(n);
    }
}