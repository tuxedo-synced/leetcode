class Solution {
    public boolean check(int[] weights , int days , int capacity){
        int t = 0 ;
        int req = 0 ;
        int n = weights.length ;
        while(t < n){
            int sum = 0 ;
            while(t < n && sum+weights[t] <= capacity) sum+=weights[t++];
            req++;
        }
        return req <= days;
    }

    public int shipWithinDays(int[] weights, int days) {
        int n = weights.length ;
        int lb = 1 ;
        int ub = 0 ;
        for(int i : weights){
            lb = Math.max(lb , i);
            ub+=i;
        }
        int ans =  -1 ;
        while(lb <= ub){
            int capacity = lb + (ub - lb)/2 ;
            if(check(weights,days,capacity)){
                ans = capacity;
                ub = capacity - 1 ;
            }else lb = capacity + 1 ;
        }
        return ans;
    }
}