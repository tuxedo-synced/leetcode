class Solution {

    public void rV(char[] s, int move,int n){
        if(move >= (n/2)) return;
        else{
            char temp = s[move];
            s[move] = s[n-move-1];
            s[n-move-1] = temp ;
            move++;
            rV(s,move,n);
        }
    }

    public void reverseString(char[] s) {
        int n = s.length;
        rV(s,0,n);
    }
}