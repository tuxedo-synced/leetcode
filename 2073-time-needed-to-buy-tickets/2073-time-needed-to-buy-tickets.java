class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int n = tickets.length ;
        int target = tickets[k];
        int ans = 0;
        int minus = 0;
       for(int i= 0 ; i < n ; i++) {
           if(tickets[i] > target){
               ans+=target;
               if(i > k) minus++;
               
           }else if(tickets[i] == target){
               ans+=target;
               if(i > k) minus++;
           }else{
               ans+=tickets[i];
           }
       }
       return ans-minus ;
    }
}