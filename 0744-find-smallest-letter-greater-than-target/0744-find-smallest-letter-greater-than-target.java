class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int n = letters.length ;
        int lb = 0 ;
        int ub = n - 1 ;
        int ans = letters[0] ;
        while(lb <= ub){
            int mid = lb + (ub-lb)/2;
            if(letters[mid] > target){
                ans = letters[mid];
                ub = mid - 1 ;
            }
            else lb = mid + 1 ;
        }
        return (char) ans;
    }
}