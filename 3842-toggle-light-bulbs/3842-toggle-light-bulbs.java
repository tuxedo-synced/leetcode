class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer,Integer> hm = new HashMap<>();
        for(int val : bulbs){
            if(!hm.containsKey(val)) hm.put(val,1);
            else{
                if(hm.get(val) == 0) hm.put(val,1);
                else hm.put(val,0);
            }
        }
        return hm.entrySet().stream().filter(entry -> entry.getValue() == 1).map(Map.Entry::getKey).sorted().collect(Collectors.toList());
    }
}