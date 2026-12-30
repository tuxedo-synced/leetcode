class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> hm = new LinkedHashMap<>();
        for(String i : arr) hm.put(i,hm.getOrDefault(i,0)+1);
        for(Map.Entry<String,Integer> t : hm.entrySet()){
            if(t.getValue() > 1) continue;
            else{
                k--;
                if(k == 0) return t.getKey();
            }
        }
        return "";
    }
}