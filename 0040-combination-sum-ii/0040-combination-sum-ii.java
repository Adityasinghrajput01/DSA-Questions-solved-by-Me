class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
         List<List<Integer>> list  = new ArrayList<>();
        backtrack(candidates,0,new ArrayList<>(),list,target);
        return list;
    }
     public void backtrack(int[] nums,int start,List<Integer>temp , List<List<Integer>> ans , int target){
        if(target==0)
        {
            ans.add(new ArrayList<>(temp));
            return;
        }
        if(target<0)
        return;
        for(int i =start;i<nums.length;i++){
             if (i > start && nums[i] == nums[i - 1]) continue;
            temp.add(nums[i]);
            backtrack(nums,i+1,temp,ans,target-nums[i]);
            temp.remove(temp.size()-1);
        }
     }
}