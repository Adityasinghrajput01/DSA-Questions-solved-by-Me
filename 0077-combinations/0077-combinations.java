class Solution {
    public List<List<Integer>> combine(int n, int k) {
        int nums[] = new int[n];
        for(int i = 1;i<=n;i++)
        nums[i-1] = i;
        List<List<Integer>> list = new ArrayList<>();
        backtrack(nums,0,new ArrayList<>(),list,k);
        return list;
    }
    public void backtrack(int nums[],int start,List<Integer> temp , List<List<Integer>>ans, int k){
        if(temp.size()==k){
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int i = start;i<nums.length;i++){
            temp.add(nums[i]);
            backtrack(nums,i+1,temp,ans,k);
            temp.remove(temp.size()-1);
        }
    }
}