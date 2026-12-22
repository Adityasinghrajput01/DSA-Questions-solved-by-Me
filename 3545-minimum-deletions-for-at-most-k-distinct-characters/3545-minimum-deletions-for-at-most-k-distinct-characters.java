class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i = 0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        if(map.size()==k)
        return 0;
        else{
            int l = map.size();
            int count = 0;
            char ch1=' ';
            while(l>k){
                 int min = Integer.MAX_VALUE;
                for(char ch : map.keySet()){
                    if(min>map.get(ch)){
                        min = map.get(ch);
                        ch1 = ch;
                    }
                }
                count = count+min;
                map.remove(ch1);
                l--;
            }
            return count;
        }
    }
}