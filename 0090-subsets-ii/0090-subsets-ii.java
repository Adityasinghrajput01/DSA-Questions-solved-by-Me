class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> list = new ArrayList<>();
        backtrack(nums,0,new ArrayList<>(),list);
        return list;
    }
    public void backtrack(int nums[],int start,List<Integer> temp , List<List<Integer>>ans){
        ans.add(new ArrayList<>(temp));
        for(int i = start;i<nums.length;i++){
            if(i>start && nums[i]==nums[i-1])
            continue;
            temp.add(nums[i]);
            backtrack(nums,i+1,temp,ans);
            temp.remove(temp.size()-1);
        }
    }
}