class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> list = new ArrayList<>();
        backtrack(s,0,"",list,0);
        return list;
    }
    public void backtrack(String s,int start,String temp,List<String>ans,int dot){
        if(dot==4)
        {
          if (start == s.length())
            ans.add(temp.substring(0,temp.length()-1));
            return;
        }
        for(int i = start;i<s.length();i++){
            String sub = s.substring(start, i + 1);
            if (sub.length() > 1 && sub.charAt(0) == '0')
                break;
            if (Integer.parseInt(sub) > 255)
                break;
            backtrack(s, i + 1, temp + sub + ".", ans, dot + 1);
        }
    }
}