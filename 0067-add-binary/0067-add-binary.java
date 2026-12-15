class Solution {
    public String addBinary(String a, String b) {
        int n1 = a.length() , n2 = b.length() ;
        int i = n1-1 , j = n2-1 ;
        StringBuilder ans = new StringBuilder();
        boolean carry = false ;
        while(i >= 0 && j >= 0){
            if(a.charAt(i) == '1' && b.charAt(j) == '1' && !carry){
                carry = true ;
                ans.append(0);
            }
            else if(a.charAt(i) == '1' && b.charAt(j) == '1' && carry){
                ans.append(1);
            }
            else if(
                    (a.charAt(i) == '0' && b.charAt(j) == '1' && !carry)
                            ||
                            (a.charAt(i) == '1' && b.charAt(j) == '0' && !carry)){
                ans.append(1);
            } else if (a.charAt(i) == '0' && b.charAt(j) == '0' && !carry) {
                ans.append(0);
            } else if (a.charAt(i) == '0' && b.charAt(j) == '0' && carry) {
                ans.append(1);
                carry = false;
            } else{
                ans.append(0);
                carry = true ;
            }
            i--;
            j--;
        }
        while(i >= 0) {
            if(carry){
                if(a.charAt(i) == '1'){
                    carry = true;
                    ans.append(0);
                }else{
                    ans.append(1);
                    carry = false;
                }
            }
            else ans.append(a.charAt(i));
            i--;
        }
        while(j >= 0) {
            if(carry){
                if(b.charAt(j) == '1'){
                    carry = true;
                    ans.append(0);
                }else{
                    ans.append(1);
                    carry = false;
                }
            }
            else ans.append(b.charAt(j));
            j--;
        }
        if(carry) ans.append(1);
        return new String(ans.reverse());
        }
    }