class Solution {
    public int romanToInt(String s) {
        Map<Character,Integer> hm = new HashMap<>();
        hm.put('I',1);
        hm.put('V',5);
        hm.put('X',10);
        hm.put('L',50);
        hm.put('C',100);
        hm.put('D',500);
        hm.put('M',1000);
        int n = s.length();
        int j ;
        int ans = 0 ;
        for(int i = 0 ; i < n ; i++){
            j = i + 1 ;
            if(j < n && hm.get(s.charAt(i)) < hm.get(s.charAt(j))){
                ans+=(hm.get(s.charAt(j)) - hm.get(s.charAt(i)));
                i++;
            }
            else ans+=hm.get(s.charAt(i));
        }
        return ans ;
    }
}