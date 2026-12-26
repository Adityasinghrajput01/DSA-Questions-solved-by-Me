class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
       TreeMap<Integer,Integer> map= new TreeMap<>();
       List<Integer> b = new ArrayList<>();
        for(int i : bulbs){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        for(int keys: map.keySet()){
           int v = map.get(keys);
           if(v%2!=0)
            b.add(keys);
        }
        return b;
    }
}