class Solution {
    public boolean checkIfExist(int[] arr) {
        Set<Integer> check = new HashSet<>();
        int countZeros = 0 ;
        for(int i : arr){
            if(i == 0) countZeros++;
            check.add(i);
        }
        if(countZeros > 1) return true;
        for(int i : arr){
            if(check.contains(2*i) && 2*i != i) return true;
        }
        return false;
    }
}