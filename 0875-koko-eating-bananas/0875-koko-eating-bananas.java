class Solution {

    public boolean check(int[] piles , int h , int speedPerHour){
        long hoursTakes = 0 ;
        for(int i : piles){
            hoursTakes += (long) Math.ceil((double) i/speedPerHour);
        }
        return hoursTakes <= h ;
    }

    public int minEatingSpeed(int[] piles, int h) {
        int low = 1 ;
        int high = Arrays.stream(piles).max().orElse(Integer.MIN_VALUE) ;
        int result = 0;
        while(low <= high){
            int mid = low + (high-low)/2 ;
            if(check(piles,h,mid)) {
                result = mid ;
                high = mid - 1 ;
            }
            else{
                low = mid + 1 ;
            }
        }
        return result ;
    }
}