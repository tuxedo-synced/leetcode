class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> memo = new HashMap<>();
        List<String> val = new ArrayList<>();
        for(int i = 0 ; i < strs.length ; i++){
            char[] ch = strs[i].toCharArray();
            Arrays.sort(ch);
            String sch = new String(ch);
            if(!memo.containsKey(sch)){
                memo.put(sch,new ArrayList<String>());
            }
            memo.get(sch).add(strs[i]);
        }
        return new ArrayList<>(memo.values());
    }
}