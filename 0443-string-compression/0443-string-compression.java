class Solution {
    public int compress(char[] chars) {
     int n = chars.length;
     int i = 0 , j = 0 ;
     String res = "";
     if(n == 1) return n ;
     while(i < n && j < n){
         int count = 0;
         while(j < n && chars[i] == chars[j]){
             count++;
             j++;
         }
         res+=chars[i];
         if(count > 1) res+=String.valueOf(count);
         i = j;
     }
     System.out.println(res);
          for(int z = 0 ; z < res.length() ; z++){
         chars[z] = res.charAt(z);
     }
     return res.length();
    }
}