class Solution {
    public int minFlips(int a, int b, int c) {
        int count = 0 ;
        for(int i = 0 ; i < 32 ; i++){
            int bit1 = (a & (1 << i)) >> i;
            int bit2 = (b & (1 << i)) >> i;
            int bit3 = (c & (1 << i)) >> i;
            if(bit3 == 1){
                if(bit1 == 0 && bit2 == 0) count++;
            }else{
                if(bit1 == 0 && bit2 == 1) count++;
                if(bit1 == 1 && bit2 == 0) count++;
                if(bit1 == 1 && bit2 == 1) count+=2;
            }
        }
            return count ;
    }
}