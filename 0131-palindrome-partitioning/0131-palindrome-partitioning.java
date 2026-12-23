class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        backtrack(s,0,new ArrayList<>(),ans);
        return ans;
    }
    public void backtrack(String s,int start,List<String>temp,List<List<String>> ans){
        if(start==s.length())
        {
            ans.add(new ArrayList<>(temp));
        }
        for(int i = start;i<s.length();i++){
            String sub = s.substring(start,i+1);
            boolean check = ispalindrome(sub);
            if(!ispalindrome(sub))
            continue;
            temp.add(sub);
            backtrack(s,i+1,temp,ans);
            temp.remove(temp.size()-1); 
        }
    }
    public boolean ispalindrome(String sub){
       StringBuilder sb = new StringBuilder(sub);
       sb.reverse();
       String t = sb.toString();
       if(t.equals(sub))
       return true;
       else 
       return false;
       //or
       //return new StringBuilder(sb).reverse().toString.equals(sub);
    }
}